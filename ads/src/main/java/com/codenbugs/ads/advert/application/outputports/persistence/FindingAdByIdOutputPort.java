package com.codenbugs.ads.advert.application.outputports.persistence;

import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FindingAdByIdOutputPort {
    List<AdsDomainEntity> findingAdsById(UUID id);
}
