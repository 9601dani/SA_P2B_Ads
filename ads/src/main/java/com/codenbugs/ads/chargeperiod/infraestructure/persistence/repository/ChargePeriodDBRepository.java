package com.codenbugs.ads.chargeperiod.infraestructure.persistence.repository;

import com.codenbugs.ads.chargeperiod.infraestructure.persistence.entity.ChargePeriodAdDBEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ChargePeriodDBRepository  extends JpaRepository<ChargePeriodAdDBEntity, Integer> {

}
