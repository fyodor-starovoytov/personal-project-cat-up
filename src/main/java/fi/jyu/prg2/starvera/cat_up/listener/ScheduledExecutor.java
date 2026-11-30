package fi.jyu.prg2.starvera.cat_up.listener;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public final class ScheduledExecutor {
    public static final ScheduledExecutorService get =
            Executors.newSingleThreadScheduledExecutor(task -> {
                Thread thread = new Thread(task, "monitor");
                thread.setDaemon(true);
                return thread;
            });

}
