package com.codenbugs.ads.adblock.application.usecase.created;

import com.codenbugs.ads.adblock.domain.AdBlockDomainEntity;
import com.codenbugs.ads.advert.domain.enums.AdsStatus;
import lombok.AllArgsConstructor;
import lombok.Value;

import java.time.LocalDate;
import java.util.UUID;

@Value
@AllArgsConstructor
public class CreateAdBlockCaseDto {
    UUID cinemaId;
    UUID walletId;
    LocalDate startDate;
    LocalDate endDate;

    public AdBlockDomainEntity toDomain() {
        return new AdBlockDomainEntity(cinemaId, walletId, AdsStatus.PENDING_PAYMENT, startDate, endDate);
    }
}
