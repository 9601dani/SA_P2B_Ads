package com.codenbugs.ads.chargeperiod.application.ports.input;

import com.codenbugs.ads.chargeperiod.domain.ChargePeriodDomainEntity;

import java.util.UUID;

public interface FindingChargeperiodByIdInputPort {
    ChargePeriodDomainEntity findingChargeperiodById(UUID id);
}
