package pl.advansoft.cottbus.order.bl.command.dto;

import lombok.Builder;

@Builder
public record CreateOrderCommand(String text) {
}
