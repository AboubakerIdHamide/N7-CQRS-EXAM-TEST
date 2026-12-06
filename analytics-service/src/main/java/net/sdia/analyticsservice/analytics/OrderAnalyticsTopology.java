package net.sdia.analyticsservice.analytics;

import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.serialization.Serdes;
import org.apache.kafka.streams.kstream.Consumed;
import org.apache.kafka.streams.kstream.Grouped;
import org.apache.kafka.streams.kstream.KStream;
import org.apache.kafka.streams.kstream.Materialized;
import org.apache.kafka.streams.kstream.TimeWindows;
import org.apache.kafka.streams.kstream.Windowed;
import org.apache.kafka.streams.StreamsBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

import java.math.BigDecimal;
import java.time.Duration;

@Configuration
public class OrderAnalyticsTopology {
    public static final String ORDER_CREATED_TOPIC = "order-created";

    @Bean
    public NewTopic orderCreatedTopic() {
        return TopicBuilder.name(ORDER_CREATED_TOPIC)
                .partitions(1)
                .replicas(1)
                .build();
    }

    @Bean
    public KStream<Windowed<String>, String> orderAnalyticsStream(
            StreamsBuilder streamsBuilder,
            OrderAnalyticsSnapshotService snapshotService
    ) {
        KStream<String, String> orders = streamsBuilder.stream(
                ORDER_CREATED_TOPIC,
                Consumed.with(Serdes.String(), Serdes.String())
        );

        KStream<Windowed<String>, String> metrics = orders
                .groupBy((orderId, orderTotal) -> "all-orders",
                        Grouped.with(Serdes.String(), Serdes.String()))
                .windowedBy(TimeWindows.ofSizeWithNoGrace(Duration.ofSeconds(5)))
                .aggregate(
                        () -> "0|0",
                        (key, orderTotal, current) -> addOrder(current, orderTotal),
                        Materialized.with(Serdes.String(), Serdes.String())
                )
                .toStream();

        metrics.peek(snapshotService::update);
        return metrics;
    }

    private String addOrder(String current, String orderTotal) {
        String[] values = current.split("\\|", 2);
        long count = Long.parseLong(values[0]) + 1;
        BigDecimal total = new BigDecimal(values[1]).add(new BigDecimal(orderTotal));
        return count + "|" + total.toPlainString();
    }
}
