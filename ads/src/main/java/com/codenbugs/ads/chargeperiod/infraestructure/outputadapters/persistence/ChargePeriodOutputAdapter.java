package com.codenbugs.ads.chargeperiod.infraestructure.outputadapters.persistence;

import com.codenbugs.ads.advert.domain.enums.AdsTargetType;
import com.codenbugs.ads.chargeperiod.application.ports.output.FindingChargeperiodByIdOutputPort;
import com.codenbugs.ads.chargeperiod.application.ports.output.FindingChargeperiodOutputPort;
import com.codenbugs.ads.chargeperiod.application.ports.output.UpdateChargeperiodOutputPort;
import com.codenbugs.ads.chargeperiod.domain.ChargePeriodDomainEntity;
import com.codenbugs.ads.chargeperiod.domain.chargePeriodTargetType;
import com.codenbugs.ads.chargeperiod.infraestructure.outputadapters.persistence.entity.ChargePeriodAdDbEntity;
import com.codenbugs.ads.chargeperiod.infraestructure.outputadapters.persistence.entity.mapper.ChargePeriodPersistenceMapper;
import com.codenbugs.ads.chargeperiod.infraestructure.outputadapters.persistence.repository.ChargePeriodDbRepository;
import com.codenbugs.ads.common.application.exception.EntityNotFount;
import com.codenbugs.ads.common.infrastructure.annotation.PersistenceAdapter;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;
import java.util.UUID;

@PersistenceAdapter
@RequiredArgsConstructor
public class ChargePeriodOutputAdapter implements FindingChargeperiodOutputPort,
        FindingChargeperiodByIdOutputPort,
        UpdateChargeperiodOutputPort {

    private final ChargePeriodPersistenceMapper chargePeriodPersistenceMapper;
    private final ChargePeriodDbRepository chargePeriodDbRepository;

    @Override
    public Optional<ChargePeriodDomainEntity> findingChargePeriods(AdsTargetType adType) {
        return chargePeriodDbRepository.findTopByAdTypeOrderByCreatedAtDesc(adType)
                .map(chargePeriodPersistenceMapper::toDomain);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ChargePeriodDomainEntity> findingChargeperiodById(UUID id){
        return chargePeriodDbRepository.findById(id)
                .map((chargePeriodPersistenceMapper::toDomain));
    }

    @Override
    @Transactional
    public  ChargePeriodDomainEntity update(UUID id, ChargePeriodDomainEntity globalCostCinema){
        ChargePeriodAdDbEntity chargePeriods = chargePeriodDbRepository.findById(id)
                .orElseThrow(() -> new EntityNotFount("El id no encontrado: "+id));

        chargePeriods.setAdType(globalCostCinema.getTargetType());
        chargePeriods.setDurationDays(globalCostCinema.getDurationDays());
        chargePeriods.setCost(globalCostCinema.getCost());
        chargePeriodDbRepository.save(chargePeriods);
        return chargePeriodPersistenceMapper.toDomain(chargePeriods);
    }

}
