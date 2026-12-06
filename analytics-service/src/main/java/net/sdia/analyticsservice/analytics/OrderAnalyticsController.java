package net.sdia.analyticsservice.analytics;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/analytics/orders")
public class OrderAnalyticsController {
    private final OrderAnalyticsSnapshotService snapshotService;

    public OrderAnalyticsController(OrderAnalyticsSnapshotService snapshotService) {
        this.snapshotService = snapshotService;
    }

    @GetMapping
    public OrderAnalyticsSnapshot getLatestWindow() {
        return snapshotService.latest();
    }
}
