package com.codenbugs.ads.advert.application.usecases.findad;

import com.codenbugs.ads.advert.application.inputports.FindingAdByIdInputPort;
import com.codenbugs.ads.advert.application.outputports.persistence.FindingAdByIdOutputPort;
import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.common.application.annotations.UseCase;
import com.codenbugs.ads.common.application.exception.EntityNotFount;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.UUID;

@UseCase
public class FindAdUseCase implements FindingAdByIdInputPort {

    private final FindingAdByIdOutputPort findingAdByIdOutputPort;

    @Autowired
    public FindAdUseCase(FindingAdByIdOutputPort findingAdByIdOutputPort) {
        this.findingAdByIdOutputPort = findingAdByIdOutputPort;
    }

    @Override
    public List<AdsDomainEntity> findAdById(UUID id) {
        return findingAdByIdOutputPort.findingAdsById(id);
    }
}
