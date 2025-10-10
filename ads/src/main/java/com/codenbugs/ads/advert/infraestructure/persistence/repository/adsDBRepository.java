package com.codenbugs.ads.advert.infraestructure.persistence.repository;

import com.codenbugs.ads.advert.infraestructure.persistence.entity.AdsDBEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface adsDBRepository extends JpaRepository<AdsDBEntity, Integer> {


}
