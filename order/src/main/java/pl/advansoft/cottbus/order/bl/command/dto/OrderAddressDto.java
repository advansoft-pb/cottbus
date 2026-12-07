package pl.advansoft.cottbus.order.bl.command.dto;

import lombok.Builder;

@Builder
public record OrderAddressDto(
        String street,
        String postalCode,
        String city,
        String houseNo
) {
}
