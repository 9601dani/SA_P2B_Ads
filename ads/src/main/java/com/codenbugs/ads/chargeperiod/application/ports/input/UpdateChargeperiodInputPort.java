package com.codenbugs.ads.chargeperiod.application.ports.input;

import com.codenbugs.ads.chargeperiod.application.useCase.update.UpdateChargeperiodDto;
import com.codenbugs.ads.chargeperiod.domain.ChargePeriodDomainEntity;

import java.util.UUID;

public interface UpdateChargeperiodInputPort {
    ChargePeriodDomainEntity updateChargeperiod(UUID id, UpdateChargeperiodDto updateChargeperiodDto);
}
