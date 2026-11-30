package fi.jyu.prg2.starvera.cat_up.listener;

import fi.jyu.prg2.starvera.cat_up.model.Notification;
import javafx.application.Platform;
import oshi.PlatformEnum;
import oshi.SystemInfo;
import oshi.software.os.OSProcess;

import java.util.function.Consumer;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class RunningAppListener {

    private final SystemInfo systemInfo = new SystemInfo();
    private final PlatformEnum platform = SystemInfo.getCurrentPlatform();
    /**
     * Initializes timer for new process checks
     * */

    private Set<String> previousProcessNames = new HashSet<>();
    private Set<Integer> previousPIDs = new HashSet<>();

    /**
     * Locates new processes based on their PID and Name, comparing them to already existing ones in local {@link #previousPIDs} and {@link #previousProcessNames}
     * */
    public void startReadingNewProcesses(Consumer<String> showNotification) {
        /**
         * Prevents already running processes jump as notifications
         * */
        for (OSProcess process : systemInfo.getOperatingSystem().getProcesses()) {
            previousPIDs.add(process.getProcessID());
            if (process.getName() != null) {
                previousProcessNames.add(process.getName().toLowerCase());
            }
        }

        /**
         * Starts the timer
         * */
        ScheduledExecutor.get.scheduleWithFixedDelay(() -> {
            List<OSProcess> systemProcesses = systemInfo.getOperatingSystem().getProcesses();
            Set<Integer> currentPIDs = new HashSet<>();
            Set<String> currentProcessNames = new HashSet<>();

            for (OSProcess process : systemProcesses) {
                int pid = process.getProcessID();
                String name = process.getName();
                if (name == null || name.isEmpty()) continue;

                String lowerName = name.toLowerCase();
                String processPath = process.getPath();

                currentPIDs.add(pid);
                currentProcessNames.add(lowerName);

                if (!previousPIDs.contains(pid) && !previousProcessNames.contains(lowerName)) {
                    boolean readSystemProcesses = false;

                    if (!readSystemProcesses && platform.getName().equalsIgnoreCase("windows")) {
                        if (processPath.contains("\\Windows\\") || lowerName.equals("svchost")) {
                            continue;
                        }
                    }


                    if (!readSystemProcesses && platform.getName().equalsIgnoreCase("linux")) {
                        if (processPath.contains("\\libexec\\") || pid < 8000 || lowerName.contains("kworker")) {
                            continue;
                        }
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
}