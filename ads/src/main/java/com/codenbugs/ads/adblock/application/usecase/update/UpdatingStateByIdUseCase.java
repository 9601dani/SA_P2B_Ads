package com.codenbugs.ads.adblock.application.usecase.update;

import com.codenbugs.ads.adblock.application.ports.input.UpdatingStateByIdInputPort;
import com.codenbugs.ads.adblock.application.ports.output.FindingAdBlockById;
import com.codenbugs.ads.adblock.application.ports.output.PayBlockAdEventPort;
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
    private final PayBlockAdEventPort payBlockAdEventPort;


    @Override
    public void updateStateById(UpdateStateCaseDto dto, boolean createEventPayment) {
        AdBlockDomainEntity adBlock = findingAdBlockById.findById(dto.getId())
                .orElseThrow(() -> new  EntityNotFount("block no encontrado para actualizar su estado."));

        AdsStatus newStatus = dto.convertTargetType();

        if (adBlock.getAdStatus() == newStatus) {
            return;
        }

        if (newStatus == AdsStatus.ACTIVE && createEventPayment) {
            adBlock.setWalletId(dto.getWalletId());
            payBlockAdEventPort.payBlockAdEvent(adBlock, dto.getId());
            return;
        }
        updatingStateByIdOutputPort.updateStateById(dto.getId(), newStatus);

    }
}
