package net.sdia.analyticsservice.analytics;

import java.math.BigDecimal;
import java.time.Instant;

public record OrderAnalyticsSnapshot(
        long orderCount,
        BigDecimal totalAmount,
        Instant windowStart,
        Instant windowEnd
) {
}
