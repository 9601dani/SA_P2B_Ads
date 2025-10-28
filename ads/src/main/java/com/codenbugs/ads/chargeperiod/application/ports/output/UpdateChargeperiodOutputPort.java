package com.codenbugs.ads.chargeperiod.application.ports.output;

import com.codenbugs.ads.chargeperiod.domain.ChargePeriodDomainEntity;

import java.util.UUID;

public interface UpdateChargeperiodOutputPort {
    ChargePeriodDomainEntity update(UUID id, ChargePeriodDomainEntity chargePeriodDomainEntity);
}
