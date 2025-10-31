package com.codenbugs.ads.advert.application.outputports.events;

import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;

import java.util.UUID;

public interface PayAdEventPort {
    void payAdEvent(AdsDomainEntity entity, UUID idAd);
}
