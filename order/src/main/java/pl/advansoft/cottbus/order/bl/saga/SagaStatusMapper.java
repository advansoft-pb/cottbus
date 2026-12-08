package pl.advansoft.cottbus.order.bl.saga;

import org.springframework.stereotype.Component;
import pl.advansoft.cottbus.common.bl.saga.SagaStatus;
import pl.advansoft.cottbus.common.domain.OrderStatus;

@Component
public class SagaStatusMapper {
    public SagaStatus orderStatusToSagaStatus(OrderStatus orderStatus) {
        return switch (orderStatus) {
            case PAID -> SagaStatus.PROCESSING;
            case APPROVED -> SagaStatus.SUCCEEDED;
            case CANCELLING -> SagaStatus.COMPENSATING;
            case CANCELLED -> SagaStatus.COMPENSATED;
            default -> SagaStatus.STARTED;
        };
    }
}
