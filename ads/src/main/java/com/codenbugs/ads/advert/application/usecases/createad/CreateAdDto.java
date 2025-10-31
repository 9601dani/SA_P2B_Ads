package com.codenbugs.ads.advert.application.usecases.createad;

import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.advert.domain.enums.AdsStatus;
import com.codenbugs.ads.advert.domain.enums.AdsTargetType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
public class CreateAdDto {
    private UUID advertiserId;
    private AdsTargetType targetType;
    private String content;
    private String imageUrl;
    private String videoUrl;
    private BigDecimal totalCost;
    private Instant startDate;
    private Instant endDate;
    private UUID walletId;

    public AdsDomainEntity toDomain(){
        return new AdsDomainEntity(advertiserId, targetType, AdsStatus.PENDING_PAYMENT, content, imageUrl, videoUrl, totalCost, startDate, endDate, walletId);
    }
}
