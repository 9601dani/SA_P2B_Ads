package com.codenbugs.ads.advert.application.usecases.changestatus;

import com.codenbugs.ads.advert.domain.enums.AdsStatus;
import lombok.Value;

import java.util.UUID;

@Value
public class ChangeStatusDto {
    UUID id;
    AdsStatus status;
}
