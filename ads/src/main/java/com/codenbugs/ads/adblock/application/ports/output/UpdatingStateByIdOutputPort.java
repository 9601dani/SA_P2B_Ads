package com.codenbugs.ads.adblock.application.ports.output;

import com.codenbugs.ads.advert.domain.enums.AdsStatus;

import java.util.UUID;

public interface UpdatingStateByIdOutputPort {
    void updateStateById(UUID id, AdsStatus status);

}
