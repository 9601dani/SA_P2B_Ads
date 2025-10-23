package com.codenbugs.ads.advert.domain.events;

import com.codenbugs.ads.advert.domain.enums.AdsTargetType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AdChargeRequestEvent {
    private UUID adId;
    private UUID advertiserId;
    private BigDecimal cost;
    private Instant requestedAt;


}
