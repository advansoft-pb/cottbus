package pl.advansoft.cottbus.common.entities.outbox;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import pl.advansoft.cottbus.common.bl.outbox.model.OutboxPayload;

public class OutboxPayloadHelper {

    private final ObjectMapper objectMapper;

    public OutboxPayloadHelper(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    <T extends OutboxPayload> T getMessagePayloadFromJsonNode(JsonNode payload, Class<T> outputType) {
        return objectMapper.convertValue(payload, outputType);
    }

    <T extends OutboxPayload> JsonNode convertMessagePayloadToJsonNode(T payload) {
        return objectMapper.convertValue(payload, JsonNode.class);
    }
}
