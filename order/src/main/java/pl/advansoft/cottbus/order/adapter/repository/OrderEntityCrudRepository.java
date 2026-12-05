package pl.advansoft.cottbus.order.adapter.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import pl.advansoft.cottbus.order.entity.OrderEntity;

import java.util.UUID;

@Repository
interface OrderEntityCrudRepository extends CrudRepository<OrderEntity, UUID> {
}

