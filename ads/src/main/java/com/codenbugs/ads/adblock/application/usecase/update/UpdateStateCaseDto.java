package com.codenbugs.ads.adblock.application.usecase.update;

import com.codenbugs.ads.advert.domain.enums.AdsStatus;
import com.codenbugs.ads.common.application.exception.InvalidPropertyEntityDomain;
import lombok.AllArgsConstructor;
import lombok.Value;

import java.util.UUID;

@Value
@AllArgsConstructor
public class UpdateStateCaseDto {
    UUID id;
    String state;
    UUID walletId;

    public AdsStatus convertTargetType() {
        try {
            return AdsStatus.valueOf(state.toUpperCase());
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new InvalidPropertyEntityDomain(
                    "El tipo de propietario '" + state + "' no es válido. Valores permitidos: "
            );
        }
    }
}
