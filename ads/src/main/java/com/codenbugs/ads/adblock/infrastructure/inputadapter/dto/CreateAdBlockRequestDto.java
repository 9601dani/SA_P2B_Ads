package com.codenbugs.ads.adblock.infrastructure.inputadapter.dto;

import com.codenbugs.ads.adblock.application.usecase.created.CreateAdBlockCaseDto;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

import java.time.LocalDate;
import java.util.UUID;

@Builder(toBuilder = true)
public record CreateAdBlockRequestDto(
        @NotNull
        UUID cinemaId,

        @NotNull
        UUID walletId,

        @NotBlank
        String startDate,

        @NotBlank
        String endDate
) {

    public CreateAdBlockCaseDto toCaseDto(){
        return new CreateAdBlockCaseDto(cinemaId, walletId, LocalDate.parse(startDate), LocalDate.parse(endDate));
    }
}
