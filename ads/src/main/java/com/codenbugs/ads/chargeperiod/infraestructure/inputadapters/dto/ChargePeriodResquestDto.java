package com.codenbugs.ads.chargeperiod.infraestructure.inputadapters.dto;

import com.codenbugs.ads.advert.domain.enums.AdsTargetType;
import com.codenbugs.ads.chargeperiod.application.useCase.update.UpdateChargeperiodDto;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public record ChargePeriodResquestDto (
        @NotNull(message = "El tipo no puede ser nulo")
        AdsTargetType targetType,

        @NotNull
        Integer durationDays,

        @NotNull(message = "El costo no puede ser nulo")
        @DecimalMin(value = "0.01", message = "El costo debe ser mayor a cero")
        BigDecimal cost

){
    public UpdateChargeperiodDto toUpdateDomain(){
        return new UpdateChargeperiodDto(targetType ,durationDays, cost);
    }
}
