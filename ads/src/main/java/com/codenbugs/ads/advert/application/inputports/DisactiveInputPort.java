package com.codenbugs.ads.advert.application.inputports;

import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;

import java.util.UUID;

public interface DisactiveInputPort {
    AdsDomainEntity disactiveAd(UUID adId);
}
