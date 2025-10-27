package com.codenbugs.ads.chargeperiod.infraestructure.inputadapters.dto;

import com.codenbugs.ads.advert.domain.enums.AdsTargetType;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.UUID;

@Builder(toBuilder = true)
public record ChargePeriodResponseDto(
    UUID id,
    AdsTargetType targetType,
    Integer durationDays,
    BigDecimal cost
) { }
