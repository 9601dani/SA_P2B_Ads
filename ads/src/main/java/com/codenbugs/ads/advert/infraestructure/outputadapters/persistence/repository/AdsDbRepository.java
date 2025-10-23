package com.codenbugs.ads.advert.infraestructure.outputadapters.persistence.repository;

import com.codenbugs.ads.advert.infraestructure.outputadapters.persistence.entity.AdsDbEntity;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface AdsDbRepository extends JpaRepository<AdsDbEntity, UUID> {
    List<AdsDbEntity> findAllByAdvertiserId(UUID advertiserId);
}
