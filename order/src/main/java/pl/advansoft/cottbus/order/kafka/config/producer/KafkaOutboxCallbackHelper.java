package pl.advansoft.cottbus.order.kafka.config.producer;

import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.common.bl.outbox.model.AbstractOutboxMessage;
import pl.advansoft.cottbus.order.util.concurrent.ListenableFutureCallback;

import java.util.function.Consumer;

@Component
public class KafkaOutboxCallbackHelper {

    public <T, U extends AbstractOutboxMessage<?>>
    ListenableFutureCallback<SendResult<String, T>> getKafkaCallback(String topiName, String itemId, String messageDtoName, U outboxMessage, Consumer<U> outboxCallback) {
        return null;
    }
}
