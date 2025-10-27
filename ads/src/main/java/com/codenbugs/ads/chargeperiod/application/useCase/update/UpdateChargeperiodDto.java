package com.codenbugs.ads.chargeperiod.application.useCase.update;

import com.codenbugs.ads.advert.domain.enums.AdsTargetType;
import com.codenbugs.ads.chargeperiod.domain.ChargePeriodDomainEntity;
import lombok.AllArgsConstructor;
import lombok.Value;

import java.math.BigDecimal;
import java.util.UUID;

@Value
@AllArgsConstructor
public class UpdateChargeperiodDto {
    AdsTargetType targetType;
    Integer durationDays;
    BigDecimal cost;

    public ChargePeriodDomainEntity toDomain(){
        return new ChargePeriodDomainEntity(targetType, durationDays, cost);
    }
}
