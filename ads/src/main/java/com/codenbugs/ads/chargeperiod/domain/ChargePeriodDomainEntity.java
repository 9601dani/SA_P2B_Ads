package com.codenbugs.ads.chargeperiod.domain;

import com.codenbugs.ads.advert.domain.enums.AdsTargetType;
import com.codenbugs.ads.common.application.annotations.DomainEntity;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.UUID;

@DomainEntity
@Getter
public class ChargePeriodDomainEntity {

    private UUID id;
    private final AdsTargetType targetType;
    private final Integer durationDays;
    private final BigDecimal cost;

    public ChargePeriodDomainEntity(AdsTargetType targetType, Integer durationDays, BigDecimal cost) {
        this.targetType = targetType;
        this.durationDays = durationDays;
        this.cost = cost;
    }

    public ChargePeriodDomainEntity(UUID id, AdsTargetType targetType, Integer durationDays, BigDecimal cost) {
        this.id = id;
        this.targetType = targetType;
        this.durationDays = durationDays;
        this.cost = cost;
    }
}
