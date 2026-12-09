package pl.advansoft.cottbus.order.kafka.config.serialization;

import java.io.Serializable;

public interface TypeDto extends Serializable {
    String getType();
}
