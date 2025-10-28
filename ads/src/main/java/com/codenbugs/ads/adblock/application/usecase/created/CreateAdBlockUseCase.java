package com.codenbugs.ads.adblock.application.usecase.created;

import com.codenbugs.ads.adblock.application.ports.input.CreatingAdBlockInputPort;
import com.codenbugs.ads.adblock.application.ports.output.FindingBlockRangeDateByCinemaIdOutputPort;
import com.codenbugs.ads.adblock.application.ports.output.FindingGlobalCostBlockAdOutputPort;
import com.codenbugs.ads.adblock.application.ports.output.StoringAdBlockOutputPort;
import com.codenbugs.ads.adblock.domain.AdBlockDomainEntity;
import com.codenbugs.ads.common.application.annotations.UseCase;
import com.codenbugs.ads.common.application.exception.EntityAlreadyExistsException;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

import java.math.BigDecimal;

@UseCase
@Validated
@RequiredArgsConstructor
public class CreateAdBlockUseCase implements CreatingAdBlockInputPort {

    private final StoringAdBlockOutputPort storingAdBlockOutputPort;
    private final FindingGlobalCostBlockAdOutputPort findingGlobalCostBlockAdOutputPort;
    private final FindingBlockRangeDateByCinemaIdOutputPort findingBlockRangeDateByCinemaIdOutputPort;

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
                domainEntity.getStartDate(),
                domainEntity.getEndDate(),
                totalPrice
        );

        storingAdBlockOutputPort.save(domainEntityWithPrice);
        // TODO: enviar evento para registrar pago y descontar de la wallet
    }
}
