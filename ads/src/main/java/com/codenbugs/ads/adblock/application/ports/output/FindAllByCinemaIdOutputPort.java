package com.codenbugs.ads.adblock.application.ports.output;

import com.codenbugs.ads.adblock.domain.AdBlockDomainEntity;

import java.util.List;
import java.util.UUID;

public interface FindAllByCinemaIdOutputPort {
    List<AdBlockDomainEntity> findAllByCinemaId(UUID cinemaId);
}
