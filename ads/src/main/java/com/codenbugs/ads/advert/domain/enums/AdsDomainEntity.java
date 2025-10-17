package com.codenbugs.ads.advert.domain.enums;

import com.codenbugs.ads.common.application.annotations.DomainEntity;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@DomainEntity
@Getter
public class AdsDomainEntity {

    private UUID id;
    private UUID advertiserId;
    private AdsTargetType adType;
    private String content;
    private String imageUrl;
    private String videoUrl;
    private Instant startDate;
    private Instant endDate;
}
