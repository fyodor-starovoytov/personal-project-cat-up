package fi.jyu.prg2.starvera.cat_up.listener;

import fi.jyu.prg2.starvera.cat_up.controller.AppChooseController;
import fi.jyu.prg2.starvera.cat_up.model.Notification;
import javafx.application.Platform;
import oshi.PlatformEnum;
import oshi.SystemInfo;
import oshi.software.os.OSProcess;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;

public class RunningAppListener {

    /**
     * Initializes timer for new process checks
     *
     */
    private static final Set<String> SYSTEM_PATH_PROCESSES = Set.of(
            "/sbin/", "/usr/sbin/", "/lib/", "/usr/lib/", "/usr/libexec/",
            "\\Windows\\", "svchost"
    );
    private final SystemInfo systemInfo = new SystemInfo();
    private ScheduledFuture<?> processesTask;
    private Set<String> previousProcessNames = new HashSet<>();
    private Set<Integer> previousPIDs = new HashSet<>();

    /**
     * Checks whether process can be categorized as a system process
     *
     */
    public static boolean isSystemProcess(OSProcess process, String processPath, String lowerName) {
        if (process.getProcessID() == 2
                || process.getParentProcessID() == 2
                || lowerName.startsWith("kworker")) {
            return true;
        }

        if (processPath == null || processPath.isEmpty()) {
            return true;
        }

        if (SystemInfo.getCurrentPlatform() == PlatformEnum.LINUX) {
            try {
                if (Integer.parseInt(process.getUserID()) < 1000) {
                    return true;
                }
            } catch (NumberFormatException ignored) {
            }
        }

        return SYSTEM_PATH_PROCESSES.stream().anyMatch(processPath::contains);
    }

    /**
     * Locates new processes based on their PID and Name, comparing them to already existing ones in local {@link #previousPIDs} and {@link #previousProcessNames}
     *
     */
    public synchronized void startReadingNewProcesses(Consumer<String> showNotification) {
        if (processesTask != null && !processesTask.isDone()) {
            return;
        }

        previousPIDs.clear();
        previousProcessNames.clear();

        // Prevents already running processes from jumping as notifications
        for (OSProcess process : systemInfo.getOperatingSystem().getProcesses()) {
            previousPIDs.add(process.getProcessID());
            if (process.getName() != null) {
                previousProcessNames.add(process.getName().toLowerCase());
            }
        }

        // Starts the timer
        processesTask = ScheduledExecutor.get.scheduleWithFixedDelay(() -> {
            List<OSProcess> systemProcesses = systemInfo.getOperatingSystem().getProcesses();
            Set<Integer> currentPIDs = new HashSet<>();
            Set<String> currentProcessNames = new HashSet<>();

            for (OSProcess process : systemProcesses) {
                int pid = process.getProcessID();
                String name = process.getName();
                if (name == null || name.isEmpty()) {
                    continue;
                }

                String lowerName = name.toLowerCase();
                String processPath = process.getPath();

                currentPIDs.add(pid);
                currentProcessNames.add(lowerName);

                if (!previousPIDs.contains(pid) && !previousProcessNames.contains(lowerName)) {
                    boolean readSystemProcesses = AppChooseController.shouldScanSystemProcesses.get();

                    if (!readSystemProcesses && isSystemProcess(process, processPath, lowerName)) {
                        continue;
                    }

                    String displayName = name.substring(0, 1).toUpperCase() + name.substring(1);
                    Platform.runLater(() -> {
                        String message = "Launched: " + displayName;
                        new Notification(
                                message,
                                "Program '" + name + "' has been just launched!\n" + processPath,
                                lowerName
                        );
                        showNotification.accept(message);
                    });
                    previousProcessNames.add(lowerName);
                }
            }

            previousPIDs = currentPIDs;
            previousProcessNames = currentProcessNames;

        }, 5, 5, TimeUnit.SECONDS);
    }

    public synchronized void stopReadingNewProcesses() {
        if (processesTask != null) {
            processesTask.cancel(false);
            processesTask = null;
        }
    }
}