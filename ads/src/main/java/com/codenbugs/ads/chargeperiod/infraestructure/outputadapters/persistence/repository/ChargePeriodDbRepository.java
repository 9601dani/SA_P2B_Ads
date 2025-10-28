package com.codenbugs.ads.chargeperiod.infraestructure.outputadapters.persistence.repository;

import com.codenbugs.ads.advert.domain.enums.AdsTargetType;
import com.codenbugs.ads.chargeperiod.domain.chargePeriodTargetType;
import com.codenbugs.ads.chargeperiod.infraestructure.outputadapters.persistence.entity.ChargePeriodAdDbEntity;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface ChargePeriodDbRepository extends JpaRepository<ChargePeriodAdDbEntity, UUID> {
    ChargePeriodAdDbEntity findByAdType(AdsTargetType adType);
    Optional<ChargePeriodAdDbEntity> findTopByAdTypeOrderByCreatedAtDesc(AdsTargetType adType);

}
