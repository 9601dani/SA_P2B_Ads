package com.codenbugs.ads.adblock.application.ports.output;

import com.codenbugs.ads.adblock.domain.AdBlockDomainEntity;

public interface StoringAdBlockOutputPort {
    void save(AdBlockDomainEntity adBlockDomainEntity);
}
