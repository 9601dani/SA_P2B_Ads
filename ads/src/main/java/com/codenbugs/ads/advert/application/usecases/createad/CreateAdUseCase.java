package com.codenbugs.ads.advert.application.usecases.createad;

import com.codenbugs.ads.adblock.application.ports.output.PayBlockAdEventPort;
import com.codenbugs.ads.adblock.application.ports.output.UpdatingStateByIdOutputPort;
import com.codenbugs.ads.advert.application.inputports.CreateAdInputPort;
import com.codenbugs.ads.advert.application.outputports.events.PayAdEventPort;
import com.codenbugs.ads.advert.application.outputports.persistence.StoringAdOutputPort;
import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.advert.domain.enums.AdsStatus;
import com.codenbugs.ads.advert.infraestructure.outputadapters.persistence.entity.mapper.AdsPersistenceMapper;
import com.codenbugs.ads.chargeperiod.application.ports.input.FindingAllChargeperiodInPort;
import com.codenbugs.ads.chargeperiod.application.ports.input.FindingTextChargeperiodInPort;
import com.codenbugs.ads.chargeperiod.application.ports.input.FindingVideoChargeperiodInPort;
import com.codenbugs.ads.chargeperiod.domain.ChargePeriodDomainEntity;
import com.codenbugs.ads.chargeperiod.infraestructure.outputadapters.persistence.repository.ChargePeriodDbRepository;
import com.codenbugs.ads.common.application.annotations.UseCase;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;


@UseCase
public class CreateAdUseCase implements CreateAdInputPort {
    private final StoringAdOutputPort storingAdOutputPort;
    private final AdsPersistenceMapper adsPersistenceMapper;
    private final ChargePeriodDbRepository chargePeriodDbRepository;
    private final FindingAllChargeperiodInPort findingTextImageChargeperiodInPort;
    private final FindingTextChargeperiodInPort findingTextChargeperiodInPort;
    private final FindingVideoChargeperiodInPort findingVideoChargeperiodInPort;
    private final PayAdEventPort payAdEventPort;
    private final UpdatingStateByIdOutputPort updatingStateByIdOutputPort;

    @Autowired
    public CreateAdUseCase(StoringAdOutputPort storingAdOutputPort, AdsPersistenceMapper adsPersistenceMapper,
                           ChargePeriodDbRepository chargePeriodDbRepository, FindingAllChargeperiodInPort findingTextImageChargeperiodInPort,
                           FindingTextChargeperiodInPort findingTextChargeperiodInPort, FindingVideoChargeperiodInPort findingVideoChargeperiodInPort,
                           PayAdEventPort payBlockAdEventPort, UpdatingStateByIdOutputPort updatingStateByIdOutputPort) {
        this.storingAdOutputPort = storingAdOutputPort;
        this.adsPersistenceMapper = adsPersistenceMapper;
        this.chargePeriodDbRepository = chargePeriodDbRepository;
        this.findingTextImageChargeperiodInPort = findingTextImageChargeperiodInPort;
        this.findingTextChargeperiodInPort = findingTextChargeperiodInPort;
        this.findingVideoChargeperiodInPort = findingVideoChargeperiodInPort;
        this.payAdEventPort = payBlockAdEventPort;
        this.updatingStateByIdOutputPort = updatingStateByIdOutputPort;
    }


    @Override
    public AdsDomainEntity create(CreateAdDto createAdDto) {
        AdsDomainEntity newAd = createAdDto.toDomain();

        ChargePeriodDomainEntity chargePeriod;
        switch (newAd.getAdType()) {
            case TEXT -> {
                chargePeriod = findingTextChargeperiodInPort.findingChargePeriod();
            }
            case VIDEO -> {
                chargePeriod = findingVideoChargeperiodInPort.findingChargePeriod();
            }
            case TEXT_IMAGE -> {
                chargePeriod = findingTextImageChargeperiodInPort.findingChargePeriod();
            }
            default -> throw new IllegalArgumentException("Tipo de anuncio no soportado: " + newAd.getAdType());
        }

        LocalDate startDate = newAd.getStartDate().atZone(ZoneOffset.UTC).toLocalDate();
        LocalDate endDate = newAd.getEndDate().atZone(ZoneOffset.UTC).toLocalDate();

        long days = ChronoUnit.DAYS.between(startDate, endDate);

        BigDecimal costPerDay = chargePeriod.getCost();
        BigDecimal totalCost = costPerDay.multiply(BigDecimal.valueOf(days));
        newAd.setTotalCost(totalCost);
        AdsDomainEntity adsSaved = storingAdOutputPort.save(newAd);

        adsSaved.setWalletId(newAd.getWalletId());

        try {
            payAdEventPort.payAdEvent(adsSaved, adsSaved.getId());
        } catch (Exception e) {
            // Si falla el envío del evento, dejamos el anuncio pendiente o manejamos error
            System.err.println("Error enviando evento de pago: " + e.getMessage());
        }

        return adsSaved;
    }
}
