package com.codenbugs.ads.adblock.application.usecase.find;

import com.codenbugs.ads.adblock.application.ports.input.FindAdBlockTopActiveByCinemaIdInputPort;
import com.codenbugs.ads.adblock.application.ports.output.FindAdBlockTopActiveByCinemaIdOutputPort;
import com.codenbugs.ads.adblock.application.ports.output.UpdatingStateByIdOutputPort;
import com.codenbugs.ads.adblock.domain.AdBlockDomainEntity;
import com.codenbugs.ads.advert.domain.enums.AdsStatus;
import com.codenbugs.ads.common.application.annotations.UseCase;
import com.codenbugs.ads.common.application.exception.EntityNotFount;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class FindAdBlockTopActiveByCinemaIdUseCase implements FindAdBlockTopActiveByCinemaIdInputPort {

    private final FindAdBlockTopActiveByCinemaIdOutputPort findAdBlockTopActiveByCinemaIdOutputPort;
    private final UpdatingStateByIdOutputPort updatingStateByIdOutputPort;

    @Override
    public AdBlockDomainEntity findTopByCinemaId(UUID cinemaId) {

        var today = LocalDate.now();

        var adBlock = findAdBlockTopActiveByCinemaIdOutputPort.findTopByCinemaId(cinemaId)
                .orElseThrow(() -> new EntityNotFount("No se encontró un AdBlock activo para el cine con id: " + cinemaId));

        if (adBlock.getEndDate().isBefore(today)) {

            updatingStateByIdOutputPort.updateStateById(adBlock.getId(), AdsStatus.EXPIRED);

            return findAdBlockTopActiveByCinemaIdOutputPort.findTopByCinemaId(cinemaId)
                    .orElseThrow(() -> new EntityNotFount("No se encontró un AdBlock activo para el cine con id: " + cinemaId));
        }

        return adBlock;
    }

}
