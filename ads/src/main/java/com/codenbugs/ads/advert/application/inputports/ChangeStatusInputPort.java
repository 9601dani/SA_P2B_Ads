package com.codenbugs.ads.advert.application.inputports;

import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.advert.domain.enums.AdsStatus;

import java.util.UUID;

public interface ChangeStatusInputPort {
    AdsDomainEntity changeStatus(UUID id, AdsStatus status);
}
