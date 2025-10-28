package com.codenbugs.ads.adblock.application.ports.input;

import com.codenbugs.ads.adblock.application.usecase.created.CreateAdBlockCaseDto;

public interface CreatingAdBlockInputPort {
    void createAdBlock(CreateAdBlockCaseDto dto);
}
