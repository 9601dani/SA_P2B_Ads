package com.codenbugs.ads.adblock.application.usecase.update;

import com.codenbugs.ads.adblock.application.ports.input.UpdatingStateByIdInputPort;
import com.codenbugs.ads.adblock.application.ports.output.FindingAdBlockById;
import com.codenbugs.ads.adblock.application.ports.output.UpdatingStateByIdOutputPort;
import com.codenbugs.ads.adblock.domain.AdBlockDomainEntity;
import com.codenbugs.ads.advert.domain.enums.AdsStatus;
import com.codenbugs.ads.common.application.annotations.UseCase;
import com.codenbugs.ads.common.application.exception.EntityNotFount;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;

@UseCase
@Validated
@RequiredArgsConstructor
public class UpdatingStateByIdUseCase implements UpdatingStateByIdInputPort {

    private final UpdatingStateByIdOutputPort updatingStateByIdOutputPort;
    private final FindingAdBlockById findingAdBlockById;

    @Override
    public void updateStateById(UpdateStateCaseDto dto) {
        AdBlockDomainEntity adBlock = findingAdBlockById.findById(dto.getId())
                .orElseThrow(() -> new  EntityNotFount("block no encontrado para actualizar su estado."));

        AdsStatus newStatus = dto.convertTargetType();

        if (adBlock.getAdStatus() == newStatus) {
            return;
//            throw new BadRequestException("El estado del bloque ya es el mismo que se intenta actualizar.");
        }

        updatingStateByIdOutputPort.updateStateById(dto.getId(), newStatus);

        if (newStatus == AdsStatus.ACTIVE) {
            //TODO: enviar evento para realizar el cobro
        }
    }
}
