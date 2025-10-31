package com.codenbugs.ads.advert.application.usecases.findall;

import com.codenbugs.ads.advert.application.inputports.FindAllInputPort;
import com.codenbugs.ads.advert.application.outputports.persistence.FindingAllOutputPort;
import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.common.application.annotations.UseCase;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@UseCase
public class FindAllUseCase implements FindAllInputPort {

    private final FindingAllOutputPort findingAllOutputPort;

    @Autowired
    public FindAllUseCase(FindingAllOutputPort findingAllOutputPort) {
        this.findingAllOutputPort = findingAllOutputPort;
    }

    @Override
    public List<AdsDomainEntity> findAll() {
        return this.findingAllOutputPort.findAll();
    }
}
