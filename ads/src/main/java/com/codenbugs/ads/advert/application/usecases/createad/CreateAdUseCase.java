package com.codenbugs.ads.advert.application.usecases.createad;

import com.codenbugs.ads.advert.application.inputports.CreateAdInputPort;
import com.codenbugs.ads.advert.application.outputports.persistence.StoringAdOutputPort;
import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.advert.domain.events.AdChargeRequestEvent;
import com.codenbugs.ads.advert.infraestructure.outputadapters.persistence.entity.mapper.AdsPersistenceMapper;
import com.codenbugs.ads.chargeperiod.infraestructure.outputadapters.persistence.entity.ChargePeriodAdDbEntity;
import com.codenbugs.ads.chargeperiod.infraestructure.outputadapters.persistence.repository.ChargePeriodDbRepository;
import com.codenbugs.ads.common.application.annotations.UseCase;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@UseCase
public class CreateAdUseCase implements CreateAdInputPort {
    private final StoringAdOutputPort storingAdOutputPort;
    private final AdsPersistenceMapper adsPersistenceMapper;
    private final ChargePeriodDbRepository chargePeriodDbRepository;

    @Autowired
    public CreateAdUseCase(StoringAdOutputPort storingAdOutputPort, AdsPersistenceMapper adsPersistenceMapper,
                           ChargePeriodDbRepository chargePeriodDbRepository) {
        this.storingAdOutputPort = storingAdOutputPort;
        this.adsPersistenceMapper = adsPersistenceMapper;
        this.chargePeriodDbRepository = chargePeriodDbRepository;
    }


    @Override
    public AdsDomainEntity create(CreateAdDto createAdDto) {
        AdsDomainEntity newAd = createAdDto.toDomain();

        AdsDomainEntity savedAd = storingAdOutputPort.save(newAd);

        ChargePeriodAdDbEntity charge = chargePeriodDbRepository.findByAdType(
                adsPersistenceMapper.toDbEntity(savedAd).getAdType()
        );

        BigDecimal cost = charge.getCost();

        AdChargeRequestEvent event = AdChargeRequestEvent.builder()
                .eventId(UUID.randomUUID())
                .adId(savedAd.getId())
                .advertiserId(savedAd.getAdvertiserId())
                .cost(cost)
                .requestedAt(Instant.now())
                .build();

        // como publicar el evento?
       // adEventPublisherOutputPort.publish(event);

        return savedAd;
    }
}
