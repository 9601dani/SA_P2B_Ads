package com.codenbugs.ads.advert.application.outputports.persistence;

import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;

import java.util.List;

public interface FindingAllActiveOutputPort {
    List<AdsDomainEntity> findAllActive();
}
