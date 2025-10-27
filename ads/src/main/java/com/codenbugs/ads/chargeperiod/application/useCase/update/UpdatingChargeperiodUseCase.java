package com.codenbugs.ads.chargeperiod.application.useCase.update;

import com.codenbugs.ads.chargeperiod.application.ports.input.UpdateChargeperiodInputPort;
import com.codenbugs.ads.chargeperiod.application.ports.output.FindingChargeperiodByIdOutputPort;
import com.codenbugs.ads.chargeperiod.application.ports.output.UpdateChargeperiodOutputPort;
import com.codenbugs.ads.chargeperiod.domain.ChargePeriodDomainEntity;
import com.codenbugs.ads.common.application.annotations.UseCase;
import com.codenbugs.ads.common.application.exception.EntityNotFount;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;

import java.util.UUID;

@UseCase
@Validated
@RequiredArgsConstructor
public class UpdatingChargeperiodUseCase implements UpdateChargeperiodInputPort{

    private final FindingChargeperiodByIdOutputPort findingChargeperiodByIdOutputPort;
    private final UpdateChargeperiodOutputPort updateChargeperiodOutputPort;

    @Override
    public ChargePeriodDomainEntity updateChargeperiod(UUID id, UpdateChargeperiodDto updateChargeperiodDto){
        ChargePeriodDomainEntity domain = updateChargeperiodDto.toDomain();

        ChargePeriodDomainEntity currentChargeperiod = findingChargeperiodByIdOutputPort.findingChargeperiodById(id)
                .orElseThrow(() -> new EntityNotFount("No se a encontrado id para actualizar, Id" + id));

        return updateChargeperiodOutputPort.update(id, domain);
    }

}
