package com.codenbugs.ads.adblock.application.ports.input;

import com.codenbugs.ads.adblock.domain.AdBlockDomainEntity;

import java.util.List;
import java.util.UUID;

public interface FindAllByCinemaIdInputPort {
    List<AdBlockDomainEntity> findAllByCinemaId(UUID cinemaId);
}
