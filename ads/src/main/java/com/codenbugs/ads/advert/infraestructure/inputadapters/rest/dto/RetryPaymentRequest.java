package com.codenbugs.ads.advert.infraestructure.inputadapters.rest.dto;

import lombok.Value;

import java.util.UUID;

@Value
public class RetryPaymentRequest {
    private UUID walletId;
}
