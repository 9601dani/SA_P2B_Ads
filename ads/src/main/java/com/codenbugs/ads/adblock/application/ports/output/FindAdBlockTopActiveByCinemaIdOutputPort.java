package com.codenbugs.ads.adblock.application.ports.output;

import com.codenbugs.ads.adblock.domain.AdBlockDomainEntity;

import java.util.Optional;
import java.util.UUID;

public interface FindAdBlockTopActiveByCinemaIdOutputPort {
    Optional<AdBlockDomainEntity> findTopByCinemaId(UUID cinemaId);
}
