package pl.advansoft.cottbus.order.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import pl.advansoft.cottbus.common.domain.OrderStatus;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "order_entity")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
public class OrderEntity {
    @Id
    private UUID id;
    private String text;
    private OrderStatus status;
    private Instant creationDate;
}
