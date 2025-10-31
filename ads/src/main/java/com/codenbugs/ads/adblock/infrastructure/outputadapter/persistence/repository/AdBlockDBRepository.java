package com.codenbugs.ads.adblock.infrastructure.outputadapter.persistence.repository;

import com.codenbugs.ads.adblock.infrastructure.outputadapter.persistence.entity.AdBlockDBEntity;
import com.codenbugs.ads.advert.domain.enums.AdsStatus;
import feign.Param;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface AdBlockDBRepository extends JpaRepository<AdBlockDBEntity, UUID> {

    @Query("""
        SELECT CASE WHEN COUNT(ab) > 0 THEN true ELSE false END
        FROM ad_block ab
        WHERE ab.cinemaId = :cinemaId
          AND ab.startDate <= :startDate
          AND ab.endDate >= :endDate
          AND ab.adStatus = 'ACTIVE'
    """)
    boolean existsByDateRangeAndRoomId(
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("cinemaId") UUID cinemaId
    );

    Optional<AdBlockDBEntity> findTopByCinemaIdAndAdStatusOrderByCreatedAtAsc(UUID cinemaId, AdsStatus adStatus);

    List<AdBlockDBEntity> findAllByCinemaId(UUID cinemaId);

}
