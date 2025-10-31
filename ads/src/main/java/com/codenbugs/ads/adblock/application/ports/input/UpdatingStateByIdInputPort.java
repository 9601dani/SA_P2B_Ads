package com.codenbugs.ads.adblock.application.ports.input;

import com.codenbugs.ads.adblock.application.usecase.update.UpdateStateCaseDto;


public interface UpdatingStateByIdInputPort {
    void updateStateById(UpdateStateCaseDto dto, boolean createEventPayment);
}
