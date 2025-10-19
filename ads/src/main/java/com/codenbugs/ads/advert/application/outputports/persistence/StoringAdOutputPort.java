package com.codenbugs.ads.advert.application.outputports.persistence;

import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;

public interface StoringAdOutputPort {
    AdsDomainEntity save(AdsDomainEntity entity);
}
