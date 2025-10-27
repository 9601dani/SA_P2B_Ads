package com.codenbugs.ads.advert.infraestructure.outputadapters.persistence;

import com.codenbugs.ads.advert.application.outputports.persistence.FindingAdByAdvertiserOutputPort;
import com.codenbugs.ads.advert.application.outputports.persistence.FindingAdByIdOutputPort;
import com.codenbugs.ads.advert.application.outputports.persistence.FindingAllActiveOutputPort;
import com.codenbugs.ads.advert.application.outputports.persistence.StoringAdOutputPort;
import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.advert.domain.enums.AdsStatus;
import com.codenbugs.ads.advert.infraestructure.outputadapters.persistence.entity.AdsDbEntity;
import com.codenbugs.ads.advert.infraestructure.outputadapters.persistence.entity.mapper.AdsPersistenceMapper;
import com.codenbugs.ads.advert.infraestructure.outputadapters.persistence.repository.AdsDbRepository;
import com.codenbugs.ads.common.infrastructure.annotation.PersistenceAdapter;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@PersistenceAdapter
public class AdsRepositoryOutputAdapter implements FindingAdByIdOutputPort, FindingAdByAdvertiserOutputPort, StoringAdOutputPort,
        FindingAllActiveOutputPort {

    private final AdsDbRepository adsDbRepository;
    private final AdsPersistenceMapper adsPersistenceMapper;

    public AdsRepositoryOutputAdapter(AdsDbRepository adsDbRepository, AdsPersistenceMapper adsPersistenceMapper) {
        this.adsDbRepository = adsDbRepository;
        this.adsPersistenceMapper = adsPersistenceMapper;
    }

    @Override
    @Transactional(propagation = Propagation.MANDATORY)
    public AdsDomainEntity save(AdsDomainEntity entity) {
        if (entity.getId() == null) {
            entity.setId(null);
        }
        AdsDbEntity adsDbEntity = adsDbRepository.save(adsPersistenceMapper.toDbEntity(entity));
        return adsPersistenceMapper.toDomainEntity(adsDbEntity);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<List<AdsDomainEntity>> findAdByAdvertiser(UUID advertiserId) {
        return Optional.of(
                adsDbRepository.findAllByAdvertiserId(advertiserId)
                        .stream()
                        .map(adsPersistenceMapper::toDomainEntity)
                        .toList()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<AdsDomainEntity> findingAdsById(UUID id) {
        return adsDbRepository.findById(id)
                .stream()
                .map(adsPersistenceMapper::toDomainEntity)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AdsDomainEntity> findAllActive() {
        return adsDbRepository.findAll()
                .stream()
                .map(adsPersistenceMapper::toDomainEntity)
                .filter(ad -> ad.getStatus() == AdsStatus.ACTIVE)
                .toList();
    }
}
