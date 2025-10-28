package com.codenbugs.ads.adblock.application.usecase.find;

import com.codenbugs.ads.adblock.application.ports.input.FindAdBlockTopActiveByCinemaIdInputPort;
import com.codenbugs.ads.adblock.application.ports.output.FindAdBlockTopActiveByCinemaIdOutputPort;
import com.codenbugs.ads.adblock.domain.AdBlockDomainEntity;
import com.codenbugs.ads.common.application.annotations.UseCase;
import com.codenbugs.ads.common.application.exception.EntityNotFount;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class FindAdBlockTopActiveByCinemaIdUseCase implements FindAdBlockTopActiveByCinemaIdInputPort {

    private final FindAdBlockTopActiveByCinemaIdOutputPort findAdBlockTopActiveByCinemaIdOutputPort;

    @Override
    public AdBlockDomainEntity findTopByCinemaId(UUID cinemaId) {
        return findAdBlockTopActiveByCinemaIdOutputPort.findTopByCinemaId(cinemaId)
                .orElseThrow(() -> new EntityNotFount("No se encontro un AdBlock activo para el cine con id: " + cinemaId));
    }

}
