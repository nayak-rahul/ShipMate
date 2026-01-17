package machineCode.Flipkart.peer_to_peer_delivery.util;


import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

public class OrderTimeoutScheduler {

    private static final ScheduledExecutorService scheduler =
            Executors.newScheduledThreadPool(1);

    private OrderTimeoutScheduler() {}

    public static ScheduledExecutorService getScheduler() {
        return scheduler;
    }
}
