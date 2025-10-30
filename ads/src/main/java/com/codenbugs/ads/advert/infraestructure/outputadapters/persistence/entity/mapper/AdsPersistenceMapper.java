package com.codenbugs.ads.advert.infraestructure.outputadapters.persistence.entity.mapper;

import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.advert.infraestructure.outputadapters.persistence.entity.AdsDbEntity;
import org.springframework.stereotype.Component;

@Component
public class AdsPersistenceMapper {
    public AdsDbEntity toDbEntity(AdsDomainEntity adsDomainEntity) {
        if(adsDomainEntity == null) { return null; }

        AdsDbEntity adsDbEntity = new AdsDbEntity();
        adsDbEntity.setId(adsDomainEntity.getId());
        adsDbEntity.setAdvertiserId(adsDomainEntity.getAdvertiserId());
        adsDbEntity.setAdType(adsDomainEntity.getAdType());
        adsDbEntity.setAdStatus(adsDomainEntity.getStatus());
        adsDbEntity.setContent(adsDomainEntity.getContent());
        adsDbEntity.setImageUrl(adsDomainEntity.getImageUrl());
        adsDbEntity.setVideoUrl(adsDomainEntity.getVideoUrl());
        adsDbEntity.setTotalCost(adsDomainEntity.getTotalCost());
        adsDbEntity.setStartDate(adsDomainEntity.getStartDate());
        adsDbEntity.setEndDate(adsDomainEntity.getEndDate());

        return adsDbEntity;
    }

    public AdsDomainEntity toDomainEntity(AdsDbEntity adsDbEntity) {
        if(adsDbEntity == null) { return null; }
        System.out.println(">>> Mapper: totalCost en DB = " + adsDbEntity.getTotalCost());

        return new AdsDomainEntity(
                adsDbEntity.getId(),
                adsDbEntity.getAdvertiserId(),
                adsDbEntity.getAdType(),
                adsDbEntity.getAdStatus(),
                adsDbEntity.getContent(),
                adsDbEntity.getImageUrl(),
                adsDbEntity.getVideoUrl(),
                adsDbEntity.getTotalCost(),
                adsDbEntity.getStartDate(),
                adsDbEntity.getEndDate()
        );

    }
}
