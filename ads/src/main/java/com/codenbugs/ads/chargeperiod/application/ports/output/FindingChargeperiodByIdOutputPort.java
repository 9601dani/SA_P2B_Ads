package com.codenbugs.ads.chargeperiod.application.ports.output;

import com.codenbugs.ads.chargeperiod.domain.ChargePeriodDomainEntity;

import java.util.Optional;
import java.util.UUID;

public interface FindingChargeperiodByIdOutputPort {
    Optional<ChargePeriodDomainEntity> findingChargeperiodById(UUID Id);
}
