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
    private AdsTargetType targetType;
    private Integer durationDays;
    private BigDecimal cost;
}
