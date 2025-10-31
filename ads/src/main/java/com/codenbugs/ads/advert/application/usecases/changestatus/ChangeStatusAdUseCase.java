package com.codenbugs.ads.advert.application.usecases.changestatus;

import com.codenbugs.ads.advert.application.inputports.ChangeStatusInputPort;
import com.codenbugs.ads.advert.application.outputports.persistence.FindingAdByIdOutputPort;
import com.codenbugs.ads.advert.application.outputports.persistence.StoringAdOutputPort;
import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.advert.domain.enums.AdsStatus;
import com.codenbugs.ads.common.application.annotations.UseCase;
import com.codenbugs.ads.common.application.exception.EntityNotFount;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.UUID;

@UseCase
public class ChangeStatusAdUseCase implements ChangeStatusInputPort {
    private final FindingAdByIdOutputPort findingAdByIdOutputPort;
    private final StoringAdOutputPort storingAdOutputPort;

    @Autowired
    public ChangeStatusAdUseCase(FindingAdByIdOutputPort findingAdByIdOutputPort, StoringAdOutputPort storingAdOutputPort) {
        this.findingAdByIdOutputPort = findingAdByIdOutputPort;
        this.storingAdOutputPort = storingAdOutputPort;
    }

    @Override
    public AdsDomainEntity changeStatus(UUID id, AdsStatus status) {
        List<AdsDomainEntity> ad = this.findingAdByIdOutputPort.findingAdsById(id);

        if(ad.isEmpty()) {
            throw new EntityNotFount("No se encontro el anuncio");
        }

        AdsDomainEntity adToChange = ad.getFirst();
        adToChange.setStatus(status);

        return this.storingAdOutputPort.save(adToChange);
    }
}
