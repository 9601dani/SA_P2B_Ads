package com.codenbugs.ads.advert.application.usecases.createad;

import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.advert.domain.enums.AdsTargetType;
import lombok.NonNull;

import java.util.UUID;
public class CreateAdDto {
    private UUID advertiserId;
    private AdsTargetType targetType;
    private String content;
    private String imageUrl;
    private String videoUrl;

    public AdsDomainEntity toDomain(){
        return new AdsDomainEntity(advertiserId, targetType, content, imageUrl, videoUrl);
    }
}
