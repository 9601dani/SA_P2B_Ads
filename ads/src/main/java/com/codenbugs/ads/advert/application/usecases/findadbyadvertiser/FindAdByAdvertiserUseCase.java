package com.codenbugs.ads.advert.application.usecases.findadbyadvertiser;

import com.codenbugs.ads.advert.application.inputports.FindingAdByAdvertiserInputPort;
import com.codenbugs.ads.advert.application.outputports.persistence.FindingAdByAdvertiserOutputPort;
import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.common.application.annotations.UseCase;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.UUID;

@UseCase
public class FindAdByAdvertiserUseCase implements FindingAdByAdvertiserInputPort {

    private final FindingAdByAdvertiserOutputPort findingAdByAdvertiserOutputPort;

    @Autowired
    public FindAdByAdvertiserUseCase(FindingAdByAdvertiserOutputPort findingAdByAdvertiserOutputPort) {
        this.findingAdByAdvertiserOutputPort = findingAdByAdvertiserOutputPort;
    }

    @Override
    public List<AdsDomainEntity> findAdByAdvertiser(UUID advertiserId) {
        return findingAdByAdvertiserOutputPort.findAdByAdvertiser(advertiserId)
                .orElseThrow( () -> new RuntimeException("No se encontraron anuncios"));
    }
}
