package com.codenbugs.ads.chargeperiod.application.useCase.findById;

import com.codenbugs.ads.chargeperiod.application.ports.input.FindingChargeperiodByIdInputPort;
import com.codenbugs.ads.chargeperiod.application.ports.output.FindingChargeperiodByIdOutputPort;
import com.codenbugs.ads.chargeperiod.domain.ChargePeriodDomainEntity;
import com.codenbugs.ads.common.application.annotations.UseCase;
import com.codenbugs.ads.common.application.exception.EntityNotFount;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class FindChargePeriodByIdUseCase implements FindingChargeperiodByIdInputPort {

    private final FindingChargeperiodByIdOutputPort findingChargeperiodByIdOutputPort;

    @Override
    public ChargePeriodDomainEntity findingChargeperiodById(UUID id){
        return findingChargeperiodByIdOutputPort.findingChargeperiodById(id)
                .orElseThrow(()-> new EntityNotFount("Sin Registros"));
    }

}
