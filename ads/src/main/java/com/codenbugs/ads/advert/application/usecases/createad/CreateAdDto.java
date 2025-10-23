package com.codenbugs.ads.advert.application.usecases.createad;

import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.advert.domain.enums.AdsStatus;
import com.codenbugs.ads.advert.domain.enums.AdsTargetType;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
public class CreateAdDto {
    private UUID advertiserId;
    private AdsTargetType targetType;
    private String content;
    private String imageUrl;
    private String videoUrl;

    public AdsDomainEntity toDomain(){
        return new AdsDomainEntity(advertiserId, targetType, AdsStatus.PENDING_PAYMENT, content, imageUrl, videoUrl);
    }
}
