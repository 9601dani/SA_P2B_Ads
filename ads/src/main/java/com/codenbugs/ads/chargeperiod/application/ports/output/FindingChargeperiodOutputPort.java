package com.codenbugs.ads.chargeperiod.application.ports.output;

import com.codenbugs.ads.advert.domain.enums.AdsTargetType;
import com.codenbugs.ads.chargeperiod.domain.ChargePeriodDomainEntity;

import java.util.Optional;

public interface FindingChargeperiodOutputPort {
    Optional<ChargePeriodDomainEntity> findingChargePeriods(AdsTargetType type);
}
