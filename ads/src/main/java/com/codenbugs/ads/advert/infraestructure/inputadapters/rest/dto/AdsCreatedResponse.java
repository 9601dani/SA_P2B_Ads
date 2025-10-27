package com.codenbugs.ads.advert.infraestructure.inputadapters.rest.dto;

import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.advert.domain.enums.AdsStatus;
import com.codenbugs.ads.advert.domain.enums.AdsTargetType;
import lombok.Value;

import java.time.Instant;
import java.util.UUID;

@Value
public class AdsCreatedResponse {

    UUID id;
    UUID advertisementId;
    AdsTargetType adType;
    AdsStatus status;
    String imageUrl;
    String videoUrl;
    Instant startDate;
    Instant endDate;

    public static AdsCreatedResponse fromDomain(AdsDomainEntity newAd) {
        return new AdsCreatedResponse(
                newAd.getId(),
                newAd.getAdvertiserId(),
                newAd.getAdType(),
                newAd.getStatus(),
                newAd.getImageUrl(),
                newAd.getVideoUrl(),
                newAd.getStartDate(),
                newAd.getEndDate()
        );
    }
}
