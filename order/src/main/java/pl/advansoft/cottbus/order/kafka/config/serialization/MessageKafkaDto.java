package pl.advansoft.cottbus.order.kafka.config.serialization;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.sql.Timestamp;

import static java.util.UUID.randomUUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessageKafkaDto<T extends Serializable> implements TypeDto, Serializable {

    private String dataId;

    private final String messageId = randomUUID().toString();

    private Timestamp createdAt;

    private String type;

    private T data;

    private String sagaId;

    protected MessageKafkaDto(String dataId, Timestamp createdAt, T data, String sageId) {
        this.dataId = dataId;
        setCreatedAt(createdAt);
        this.data = data;
        this.sagaId = sageId;
        this.type = this.getClass().getName();
    }

    public Timestamp getCreatedAt() {
        return new Timestamp(System.currentTimeMillis());
    }

    @Override
    public String getType() {
        return type;
    }

    private void setCreatedAt(Timestamp createdAt) {
        if (createdAt == null) {
            createdAt = new Timestamp(System.currentTimeMillis());
        }
        this.createdAt = createdAt;
    }
}

