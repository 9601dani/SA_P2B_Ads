package com.codenbugs.ads.chargeperiod.application.useCase.find;

import com.codenbugs.ads.advert.domain.enums.AdsTargetType;
import com.codenbugs.ads.chargeperiod.application.ports.input.FindingAllChargeperiodInPort;
import com.codenbugs.ads.chargeperiod.application.ports.input.FindingVideoChargeperiodInPort;
import com.codenbugs.ads.chargeperiod.application.ports.output.FindingChargeperiodOutputPort;
import com.codenbugs.ads.chargeperiod.domain.ChargePeriodDomainEntity;
import com.codenbugs.ads.chargeperiod.domain.chargePeriodTargetType;
import com.codenbugs.ads.common.application.annotations.UseCase;
import com.codenbugs.ads.common.application.exception.EntityNotFount;
import lombok.RequiredArgsConstructor;

@UseCase
@RequiredArgsConstructor
public class FindingChargeperiorVideoUseCase implements FindingVideoChargeperiodInPort {

    private final FindingChargeperiodOutputPort findingChargeperiodOutputPort;

    @Override
    public ChargePeriodDomainEntity findingChargePeriod(){
        return  findingChargeperiodOutputPort.findingChargePeriods(AdsTargetType.VIDEO)
                .orElseThrow(() -> new EntityNotFount("No se ha configurado los anuncios de Video"));
    }
}
