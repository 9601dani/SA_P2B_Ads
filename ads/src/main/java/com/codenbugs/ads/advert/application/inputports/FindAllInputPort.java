package com.codenbugs.ads.advert.application.inputports;

import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;

import java.util.List;

public interface FindAllInputPort {
    List<AdsDomainEntity> findAll();
}
