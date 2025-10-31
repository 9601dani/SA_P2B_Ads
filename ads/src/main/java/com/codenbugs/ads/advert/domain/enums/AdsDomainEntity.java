package com.codenbugs.ads.advert.domain.enums;

import com.codenbugs.ads.common.application.annotations.DomainEntity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@DomainEntity
@Getter
@Setter
public class AdsDomainEntity {

    private UUID id;
    private final UUID advertiserId;
    private final AdsTargetType adType;
    private AdsStatus status;
    private final String content;
    private final String imageUrl;
    private final String videoUrl;
    private BigDecimal totalCost;
    private final Instant startDate;
    private final Instant endDate;

    @Setter
    private UUID walletId;

    public AdsDomainEntity(UUID id, UUID advertiserId, AdsTargetType adType, AdsStatus status, String content, String imageUrl, String videoUrl, BigDecimal totalCost, Instant startDate, Instant endDate) {
        this.id = id;
        this.advertiserId = advertiserId;
        this.adType = adType;
        this.status = status;
        this.content = content;
        this.imageUrl = imageUrl;
        this.videoUrl = videoUrl;
        this.totalCost = totalCost;
        this.startDate = startDate;
        this.endDate = endDate;
    }


    public AdsDomainEntity(UUID advertiserId, AdsTargetType targetType, AdsStatus adsStatus, String content, String imageUrl, String videoUrl, BigDecimal totalCost, Instant startDate, Instant endDate) {
        this.advertiserId = advertiserId;
        this.adType = targetType;
        this.status = adsStatus;
        this.content = content;
        this.imageUrl = imageUrl;
        this.videoUrl = videoUrl;
        this.totalCost = totalCost;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // constructtor con el id de la wallet para descontar
    public AdsDomainEntity(UUID advertiserId, AdsTargetType targetType, AdsStatus adsStatus, String content, String imageUrl, String videoUrl, BigDecimal totalCost, Instant startDate, Instant endDate, UUID walletId) {
        this.advertiserId = advertiserId;
        this.adType = targetType;
        this.status = adsStatus;
        this.content = content;
        this.imageUrl = imageUrl;
        this.videoUrl = videoUrl;
        this.totalCost = totalCost;
        this.startDate = startDate;
        this.endDate = endDate;
        this.walletId = walletId;
    }
}
