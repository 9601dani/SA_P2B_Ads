package com.codenbugs.ads.adblock.application.usecase.created;

import com.codenbugs.ads.adblock.application.ports.input.CreatingAdBlockInputPort;
import com.codenbugs.ads.adblock.application.ports.output.*;
import com.codenbugs.ads.adblock.application.usecase.update.UpdateStateCaseDto;
import com.codenbugs.ads.adblock.domain.AdBlockDomainEntity;
import com.codenbugs.ads.advert.domain.enums.AdsStatus;
import com.codenbugs.ads.common.application.annotations.UseCase;
import com.codenbugs.ads.common.application.exception.EntityAlreadyExistsException;
import com.codenbugs.ads.common.infrastructure.exception.BadRequestException;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;
import java.util.UUID;

@UseCase
@Validated
@RequiredArgsConstructor
public class CreateAdBlockUseCase implements CreatingAdBlockInputPort {

    private final StoringAdBlockOutputPort storingAdBlockOutputPort;
    private final FindingGlobalCostBlockAdOutputPort findingGlobalCostBlockAdOutputPort;
    private final FindingBlockRangeDateByCinemaIdOutputPort findingBlockRangeDateByCinemaIdOutputPort;
    private final PayBlockAdEventPort payBlockAdEventPort;
    private final UpdatingStateByIdOutputPort updatingStateByIdOutputPort;

    @Override
    @Transactional
    public void createAdBlock(CreateAdBlockCaseDto dto) {
        AdBlockDomainEntity domainEntity = dto.toDomain();

        // validate no traslapes en funciones
        if (findingBlockRangeDateByCinemaIdOutputPort.existRegistersRangeDate(domainEntity.getCinemaId(), domainEntity.getStartDate(), domainEntity.getEndDate())) {
            throw new EntityAlreadyExistsException("El bloqueo de publicidad ya existe en el rango de fechas indicado para el cine.");
        }

        // obtener el precio a pagar config global
        BigDecimal cotePerDay = findingGlobalCostBlockAdOutputPort.findGlobalCostBlockAd();
        BigDecimal totalPrice = cotePerDay.multiply(BigDecimal.valueOf(domainEntity.getDurationDays()));

        AdBlockDomainEntity domainEntityWithPrice = new AdBlockDomainEntity(
                domainEntity.getCinemaId(),
                domainEntity.getAdStatus(),
                domainEntity.getDurationDays(),
                domainEntity.getStartDate(),
                domainEntity.getEndDate(),
                totalPrice,
                domainEntity.getWalletId()
        );

        UUID idAdBlock =  storingAdBlockOutputPort.save(domainEntityWithPrice);
        try {
            payBlockAdEventPort.payBlockAdEvent(domainEntityWithPrice, idAdBlock);
        } catch (Exception e) {
            updatingStateByIdOutputPort.updateStateById(idAdBlock, AdsStatus.REJECTED);
            throw new BadRequestException("Error al procesar el pago del bloqueo de publicidad: ");
        }
    }
}
