package pl.advansoft.cottbus.order.bl.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "cottbus-order")
public class OrderServiceConfigProperties {
    private String orderCreatedEventsTopicName;
    private String orderPaidEventsTopicName;
    private String paymentStatusEventsTopicName;
    private String orderCancellingEventsTopicName;
    private String restaurantApprovalEventsTopicName;
}
