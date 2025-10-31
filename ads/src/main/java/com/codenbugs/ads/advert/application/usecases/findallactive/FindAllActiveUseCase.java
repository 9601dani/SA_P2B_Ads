package com.codenbugs.ads.advert.application.usecases.findallactive;

import com.codenbugs.ads.advert.application.inputports.FindAllActiveInputPort;
import com.codenbugs.ads.advert.application.outputports.persistence.FindingAllActiveOutputPort;
import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.common.application.annotations.UseCase;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@UseCase
public class FindAllActiveUseCase implements FindAllActiveInputPort {
    private final FindingAllActiveOutputPort findingAllActiveOutputPort;

    @Autowired
    public FindAllActiveUseCase(FindingAllActiveOutputPort findingAllActiveOutputPort) {
        this.findingAllActiveOutputPort = findingAllActiveOutputPort;
    }

    @Override
    public List<AdsDomainEntity> findAllActive() {
        return findingAllActiveOutputPort.findAllActive();
    }
}
