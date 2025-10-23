package com.codenbugs.ads.advert.application.inputports;

import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;

import java.util.List;
import java.util.UUID;

public interface FindingAdByAdvertiserInputPort {
    List<AdsDomainEntity> findAdByAdvertiser(UUID advertiserId);
}
