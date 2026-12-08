package fi.jyu.prg2.starvera.cat_up.listener;

import fi.jyu.prg2.starvera.cat_up.controller.AppChooseController;
import fi.jyu.prg2.starvera.cat_up.model.Notification;
import javafx.application.Platform;
import oshi.SystemInfo;
import oshi.software.os.OSProcess;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.Set;
import java.util.Stack;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

//TODO UNIT TESTS

public class DownloadFolderListener {

    private final String HOME = System.getProperty("user.home");
    private final Path PATH_DOWNLOADS = Paths.get(HOME, "Downloads");

    private Set<Path> previousDownloads;
    private Set<Path> downloads;

    private ScheduledFuture<?> downloadsTask;

    /**
     * Reads all already installed files to avoid notifications on those.
     *
     */
    public void readDownloads() {
        try (Stream<Path> stream = Files.list(PATH_DOWNLOADS)) {
            previousDownloads = stream.collect(Collectors.toSet());
        } catch (IOException e) {
            System.out.println("Error: Couldn't find 'Downloads' folder");
            throw new RuntimeException(e);
        }
    }

    public void startReadingDownloads(Consumer<String> showNotification) {
        if (downloadsTask != null && !downloadsTask.isDone()) {
            return;
        }

        readDownloads();

        downloadsTask = ScheduledExecutor.get.scheduleWithFixedDelay(() -> {
            try (Stream<Path> stream = Files.list(PATH_DOWNLOADS)) {

                downloads = stream.collect(Collectors.toSet());

                for (Path download : downloads) {
                    if (!previousDownloads.contains(download)) {
                        String name = download.getFileName().toString();
                        String message = "Downloads: " + name;

                        Platform.runLater(() -> {
                            new Notification(message,
                                    "File '" + name + "' had appeared in downloads",
                                    "file_appeared");

                            showNotification.accept(message);
                        });
                    }
                }
                previousDownloads = downloads;

            } catch (IOException e) {
                System.out.println("Error: Couldn't find 'Downloads' folder");
                throw new RuntimeException(e);
            }
        }, 5, 5, TimeUnit.SECONDS);
    }

    public void stopReadingDownloads() {
        if (downloadsTask != null) {
            downloadsTask.cancel(false);
            downloadsTask = null;
        }
    }
}