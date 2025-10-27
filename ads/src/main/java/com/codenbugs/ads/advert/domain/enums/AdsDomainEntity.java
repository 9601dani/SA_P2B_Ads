package com.codenbugs.ads.advert.domain.enums;

import com.codenbugs.ads.common.application.annotations.DomainEntity;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@DomainEntity
@Getter
@Setter
public class AdsDomainEntity {

    private UUID id;
    private final UUID advertiserId;
    private final AdsTargetType adType;
    private final AdsStatus status;
    private final String content;
    private final String imageUrl;
    private final String videoUrl;
    private final Instant startDate;
    private final Instant endDate;

    public AdsDomainEntity(UUID advertiserId, AdsTargetType adType, AdsStatus status, String content, String imageUrl, String videoUrl) {
        this.advertiserId = advertiserId;
        this.adType = adType;
        this.status = status;
        this.content = content;
        this.imageUrl = imageUrl;
        this.videoUrl = videoUrl;
        this.startDate = Instant.now();
        this.endDate = Instant.now();
    }

    public AdsDomainEntity(UUID id, UUID advertiserId, AdsTargetType adType, AdsStatus status, String content, String imageUrl, String videoUrl, Instant startDate, Instant endDate) {
        this.id = id;
        this.advertiserId = advertiserId;
        this.adType = adType;
        this.status = status;
        this.content = content;
        this.imageUrl = imageUrl;
        this.videoUrl = videoUrl;
        this.startDate = startDate;
        this.endDate = endDate;
    }


    public AdsDomainEntity(UUID advertiserId, AdsTargetType targetType, AdsStatus adsStatus, String content, String imageUrl, String videoUrl, Instant startDate, Instant endDate) {
        this.advertiserId = advertiserId;
        this.adType = targetType;
        this.status = adsStatus;
        this.content = content;
        this.imageUrl = imageUrl;
        this.videoUrl = videoUrl;
        this.startDate = startDate;
        this.endDate = endDate;
    }
}
