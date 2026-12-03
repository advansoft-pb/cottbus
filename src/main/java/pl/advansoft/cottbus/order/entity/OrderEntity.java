package pl.advansoft.cottbus.order.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import pl.advansoft.cottbus.common.domain.OrderStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "order_entity")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
public class OrderEntity {

    public static final String FAILURE_MESSAGE_DELIMITER = ";";

    @Id
    private UUID id;

    @Column(nullable = false)
    private UUID customerId;

    @Column(nullable = false)
    private UUID restaurantId;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false)
    private OrderStatus status;

    @Column(nullable = false)
    private Instant creationDate;

    private String failureMessages;

    private String text;
}
