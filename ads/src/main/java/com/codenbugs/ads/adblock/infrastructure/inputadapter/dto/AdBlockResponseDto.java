package com.codenbugs.ads.adblock.infrastructure.inputadapter.dto;

import lombok.Builder;

import java.util.UUID;

@Builder(toBuilder = true)
public record AdBlockResponseDto(
        UUID id,
        UUID cinemaId,
        String adStatus,
        Integer durationDays,
        String startDate,
        String endDate,
        String pricePaid
) {
}
