package com.codenbugs.ads.adblock.infrastructure.outputadapter.client.dto;

import lombok.Builder;

import java.math.BigDecimal;
import java.util.UUID;

@Builder(toBuilder = true)
public record GlobalCostCinemaResponseDto(
        UUID id,
        BigDecimal cost
) {
}
