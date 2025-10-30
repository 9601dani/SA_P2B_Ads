package com.codenbugs.ads.advert.infraestructure.inputadapters.rest.dto;

import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.advert.domain.enums.AdsStatus;
import com.codenbugs.ads.advert.domain.enums.AdsTargetType;
import lombok.Value;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Value
public class AdsCreatedResponse {

    UUID id;
    UUID advertisementId;
    AdsTargetType adType;
    AdsStatus status;
    String content;
    String imageUrl;
    String videoUrl;
    BigDecimal totalCost;
    Instant startDate;
    Instant endDate;

    public static AdsCreatedResponse fromDomain(AdsDomainEntity newAd) {
        return new AdsCreatedResponse(
                newAd.getId(),
                newAd.getAdvertiserId(),
                newAd.getAdType(),
                newAd.getStatus(),
                newAd.getContent(),
                newAd.getImageUrl(),
                newAd.getVideoUrl(),
                newAd.getTotalCost(),
                newAd.getStartDate(),
                newAd.getEndDate()
        );
    }
}
