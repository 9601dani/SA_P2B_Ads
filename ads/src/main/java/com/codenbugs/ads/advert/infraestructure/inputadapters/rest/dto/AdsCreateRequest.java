package com.codenbugs.ads.advert.infraestructure.inputadapters.rest.dto;

import com.codenbugs.ads.advert.application.usecases.createad.CreateAdDto;
import com.codenbugs.ads.advert.domain.enums.AdsTargetType;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Value;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Value
public class AdsCreateRequest {
    @NotBlank
    private UUID advertiserId;
    @NotBlank
    private String targetType;
    @NotBlank
    private String content;
    private String imageUrl;
    private String videoUrl;
    @NotBlank
    private Instant startDate;
    @NotBlank
    private Instant endDate;
    @NotBlank
    private UUID walletId;

    public CreateAdDto toDomain() {
        return new CreateAdDto(
                advertiserId,
                AdsTargetType.valueOf(targetType.toUpperCase()),
                content,
                imageUrl,
                videoUrl,
                BigDecimal.ZERO,
                startDate,
                endDate,
                walletId
        );
    }
}
