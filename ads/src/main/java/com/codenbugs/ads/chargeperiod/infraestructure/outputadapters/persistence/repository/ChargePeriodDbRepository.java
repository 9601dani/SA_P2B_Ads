package com.codenbugs.ads.chargeperiod.infraestructure.outputadapters.persistence.repository;

import com.codenbugs.ads.chargeperiod.infraestructure.outputadapters.persistence.entity.ChargePeriodAdDbEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ChargePeriodDbRepository extends JpaRepository<ChargePeriodAdDbEntity, UUID> {

}
