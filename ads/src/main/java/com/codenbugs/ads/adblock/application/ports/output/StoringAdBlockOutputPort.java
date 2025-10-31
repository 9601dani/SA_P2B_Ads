package com.codenbugs.ads.adblock.application.ports.output;

import com.codenbugs.ads.adblock.domain.AdBlockDomainEntity;

import java.util.UUID;

public interface StoringAdBlockOutputPort {
    UUID save(AdBlockDomainEntity adBlockDomainEntity);
}
