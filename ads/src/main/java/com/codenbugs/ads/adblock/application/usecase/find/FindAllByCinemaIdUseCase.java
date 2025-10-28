package com.codenbugs.ads.adblock.application.usecase.find;

import com.codenbugs.ads.adblock.application.ports.input.FindAllByCinemaIdInputPort;
import com.codenbugs.ads.adblock.application.ports.output.FindAllByCinemaIdOutputPort;
import com.codenbugs.ads.adblock.domain.AdBlockDomainEntity;
import com.codenbugs.ads.common.application.annotations.UseCase;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class FindAllByCinemaIdUseCase implements FindAllByCinemaIdInputPort {

    private final FindAllByCinemaIdOutputPort findAllByCinemaIdOutputPort;

    @Override
    public List<AdBlockDomainEntity> findAllByCinemaId(UUID cinemaId) {
        return findAllByCinemaIdOutputPort.findAllByCinemaId(cinemaId);
    }
}
