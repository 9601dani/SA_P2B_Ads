package com.codenbugs.ads.advert.application.outputports.persistence;

import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;

import java.util.List;
import java.util.UUID;

public interface FindingAdByAdvertiserOutputPort {
    List<AdsDomainEntity> findAdByAdvertiser(UUID advertiserId);
}
