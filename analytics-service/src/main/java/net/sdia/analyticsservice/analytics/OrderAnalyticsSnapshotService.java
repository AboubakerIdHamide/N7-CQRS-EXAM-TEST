package net.sdia.analyticsservice.analytics;

import org.apache.kafka.streams.kstream.Windowed;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.concurrent.atomic.AtomicReference;

@Service
public class OrderAnalyticsSnapshotService {
    private final AtomicReference<OrderAnalyticsSnapshot> latest = new AtomicReference<>(
            new OrderAnalyticsSnapshot(0, BigDecimal.ZERO, null, null)
    );

    public void update(Windowed<String> window, String encodedMetrics) {
        String[] values = encodedMetrics.split("\\|", 2);
        OrderAnalyticsSnapshot snapshot = new OrderAnalyticsSnapshot(
                Long.parseLong(values[0]),
                new BigDecimal(values[1]),
                Instant.ofEpochMilli(window.window().start()),
                Instant.ofEpochMilli(window.window().end())
        );
        latest.set(snapshot);
    }

    public OrderAnalyticsSnapshot latest() {
        return latest.get();
    }
}
