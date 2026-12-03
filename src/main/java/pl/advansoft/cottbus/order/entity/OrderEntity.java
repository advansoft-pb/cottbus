package pl.advansoft.cottbus.order.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "orderen")
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
public class OrderEntity {
    @Id
    private UUID id;
    private String text;
}
