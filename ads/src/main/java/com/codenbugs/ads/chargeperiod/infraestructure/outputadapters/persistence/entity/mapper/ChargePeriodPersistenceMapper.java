package com.codenbugs.ads.chargeperiod.infraestructure.outputadapters.persistence.entity.mapper;

import com.codenbugs.ads.chargeperiod.domain.ChargePeriodDomainEntity;
import com.codenbugs.ads.chargeperiod.infraestructure.outputadapters.persistence.entity.ChargePeriodAdDbEntity;
import org.springframework.stereotype.Component;

@Component
public class ChargePeriodPersistenceMapper {
    public ChargePeriodDomainEntity toDomain(ChargePeriodAdDbEntity chargePeriodAdDbEntity) {
        if (chargePeriodAdDbEntity == null) {
            return null;
        }

        return new ChargePeriodDomainEntity(chargePeriodAdDbEntity.getId(),
                chargePeriodAdDbEntity.getAdType(),
                chargePeriodAdDbEntity.getDurationDays(),
                chargePeriodAdDbEntity.getCost());
    }

    public ChargePeriodAdDbEntity toDbEntity(ChargePeriodDomainEntity chargePeriodDomainEntity){
        if(chargePeriodDomainEntity == null){
            return  null;
        }

        return ChargePeriodAdDbEntity.builder()
                .adType(chargePeriodDomainEntity.getTargetType())
                .durationDays(chargePeriodDomainEntity.getDurationDays())
                .cost(chargePeriodDomainEntity.getCost())
                .build();
    }
}
