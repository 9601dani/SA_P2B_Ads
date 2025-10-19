package com.codenbugs.ads.advert.application.inputports;

import com.codenbugs.ads.advert.application.usecases.createad.CreateAdDto;
import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;

public interface CreateAdInputPort {
    AdsDomainEntity create(CreateAdDto createAdDto);
}
