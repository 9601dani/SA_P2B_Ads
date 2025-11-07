package com.codenbugs.ads.advert.application.outputports.events;

import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;

public interface AdPaidEventPort {
    void publishAdPaidEvent(AdsDomainEntity ad);
}
