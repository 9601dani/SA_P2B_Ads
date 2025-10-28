package com.codenbugs.ads.adblock.application.ports.input;

import com.codenbugs.ads.adblock.domain.AdBlockDomainEntity;

import java.util.UUID;

public interface FindAdBlockTopActiveByCinemaIdInputPort {
    AdBlockDomainEntity findTopByCinemaId(UUID cinemaId);
}
