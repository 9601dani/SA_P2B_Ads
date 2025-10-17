package com.codenbugs.ads.advert.infraestructure.outputadapters.persistence.entity.mapper;

import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.advert.infraestructure.outputadapters.persistence.entity.AdsDbEntity;
import org.springframework.stereotype.Component;

@Component
public class AdsPersistenceMapper {
    public AdsDbEntity toDbEntity(AdsDomainEntity adsDomainEntity) {return null;}
    public AdsDomainEntity toDomainEntity(AdsDbEntity adsDbEntity) {return null;}
}
