package com.codenbugs.ads.advert.application.outputports.persistence;

import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;

import java.util.UUID;

public interface FindingAdByIdAdOutputPort {
    AdsDomainEntity findById(UUID id);
}
