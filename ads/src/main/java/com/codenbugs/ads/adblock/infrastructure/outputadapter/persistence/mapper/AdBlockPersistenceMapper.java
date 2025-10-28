package com.codenbugs.ads.adblock.infrastructure.outputadapter.persistence.mapper;

import com.codenbugs.ads.adblock.domain.AdBlockDomainEntity;
import com.codenbugs.ads.adblock.infrastructure.outputadapter.persistence.entity.AdBlockDBEntity;
import org.springframework.stereotype.Component;

@Component
public class AdBlockPersistenceMapper {

    public AdBlockDomainEntity toDomain(AdBlockDBEntity dbEntity) {
        if (dbEntity == null) {
            return null;
        }

        return new AdBlockDomainEntity(
                dbEntity.getId(),
                dbEntity.getCinemaId(),
                dbEntity.getAdStatus(),
                dbEntity.getDurationDays(),
                dbEntity.getStartDate(),
                dbEntity.getEndDate(),
                dbEntity.getPricePaid()
        );
    }

    public AdBlockDBEntity toDB(AdBlockDomainEntity entity) {
        if (entity == null) {
            return null;
        }

        return AdBlockDBEntity.builder()
                .cinemaId(entity.getCinemaId())
                .adStatus(entity.getAdStatus())
                .durationDays(entity.getDurationDays())
                .startDate(entity.getStartDate())
                .endDate(entity.getEndDate())
                .pricePaid(entity.getPricePaid())
                .build();
    }
}
