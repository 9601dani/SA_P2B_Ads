package com.codenbugs.ads.adblock.infrastructure.outputadapter.persistence;

import com.codenbugs.ads.adblock.application.ports.output.*;
import com.codenbugs.ads.adblock.domain.AdBlockDomainEntity;
import com.codenbugs.ads.adblock.infrastructure.outputadapter.persistence.entity.AdBlockDBEntity;
import com.codenbugs.ads.adblock.infrastructure.outputadapter.persistence.mapper.AdBlockPersistenceMapper;
import com.codenbugs.ads.adblock.infrastructure.outputadapter.persistence.repository.AdBlockDBRepository;
import com.codenbugs.ads.advert.domain.enums.AdsStatus;
import com.codenbugs.ads.common.application.exception.EntityNotFount;
import com.codenbugs.ads.common.infrastructure.annotation.PersistenceAdapter;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@PersistenceAdapter
@RequiredArgsConstructor
public class AdBlockRepositoryAdapter implements StoringAdBlockOutputPort, FindingBlockRangeDateByCinemaIdOutputPort,
        FindAdBlockTopActiveByCinemaIdOutputPort, FindAllByCinemaIdOutputPort, UpdatingStateByIdOutputPort, FindingAdBlockById {

    private final AdBlockDBRepository adBlockDBRepository;
    private final AdBlockPersistenceMapper adBlockPersistenceMapper;

    @Override
    @Transactional
    public UUID save(AdBlockDomainEntity adBlockDomainEntity) {
        AdBlockDBEntity dbEntity = adBlockPersistenceMapper.toDB(adBlockDomainEntity);
        var adBlock = adBlockDBRepository.save(dbEntity);
        return adBlock.getId();
    }

    @Override
    public boolean existRegistersRangeDate(UUID cinemaId, LocalDate startDate, LocalDate endDate) {
        return adBlockDBRepository.existsByDateRangeAndRoomId(startDate, endDate, cinemaId);
    }

    @Override
    public Optional<AdBlockDomainEntity> findTopByCinemaId(UUID cinemaId) {
        return adBlockDBRepository.findTopByCinemaIdAndAdStatusOrderByCreatedAtAsc(cinemaId, AdsStatus.ACTIVE)
                .map(adBlockPersistenceMapper::toDomain);
    }

    @Override
    public List<AdBlockDomainEntity> findAllByCinemaId(UUID cinemaId) {
        return adBlockDBRepository.findAllByCinemaId(cinemaId).stream()
                .map(adBlockPersistenceMapper::toDomain)
                .toList();
    }

    @Override
    public void updateStateById(UUID id, AdsStatus status) {
        AdBlockDBEntity dbEntity = adBlockDBRepository.findById(id)
                .orElseThrow(() -> new EntityNotFount("AdBlock with id " + id + " not found"));
        dbEntity.setAdStatus(status);
        adBlockDBRepository.save(dbEntity);
    }

    @Override
    public Optional<AdBlockDomainEntity> findById(UUID id) {
        return adBlockDBRepository.findById(id)
                .map(adBlockPersistenceMapper::toDomain);
    }
}
