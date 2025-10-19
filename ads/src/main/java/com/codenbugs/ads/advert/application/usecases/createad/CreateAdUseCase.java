package com.codenbugs.ads.advert.application.usecases.createad;

import com.codenbugs.ads.advert.application.inputports.CreateAdInputPort;
import com.codenbugs.ads.advert.application.outputports.persistence.StoringAdOutputPort;
import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.common.application.annotations.UseCase;
import jakarta.persistence.Id;
import org.springframework.beans.factory.annotation.Autowired;

@UseCase
public class CreateAdUseCase implements CreateAdInputPort {

    @Autowired
    private final StoringAdOutputPort storingAdOutputPort;
    public CreateAdUseCase(StoringAdOutputPort storingAdOutputPort) {
        this.storingAdOutputPort = storingAdOutputPort;
    }


    @Override
    public AdsDomainEntity create(CreateAdDto createAdDto) {
       AdsDomainEntity newAd = createAdDto.toDomain();
       return storingAdOutputPort.save(newAd);
    }
}
