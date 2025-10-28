package com.codenbugs.ads.adblock.domain;

import com.codenbugs.ads.advert.domain.enums.AdsStatus;
import com.codenbugs.ads.common.application.annotations.DomainEntity;
import com.codenbugs.ads.common.application.exception.InvalidPropertyEntityDomain;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@DomainEntity
@Getter
public class AdBlockDomainEntity {
    private UUID id;
    private UUID cinemaId;
    private AdsStatus adStatus;
    private Integer durationDays;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal pricePaid;

    public AdBlockDomainEntity(UUID id, UUID cinemaId, AdsStatus adStatus, Integer durationDays,
                               LocalDate startDate, LocalDate endDate, BigDecimal pricePaid) {
        this.id = id;
        this.cinemaId = cinemaId;
        this.adStatus = adStatus;
        this.durationDays = durationDays;
        this.startDate = startDate;
        this.endDate = endDate;
        this.pricePaid = pricePaid;
    }

    // Constructor without id for creating new entities
    public AdBlockDomainEntity(UUID cinemaId, AdsStatus adStatus,
                               LocalDate startDate, LocalDate endDate) {
        this.cinemaId = cinemaId;
        this.adStatus = adStatus;
        this.startDate = startDate;
        this.endDate = endDate;
        this.validate();
        this.calculateDurationDays();
    }

    public AdBlockDomainEntity(UUID cinemaId, AdsStatus adStatus,
                               LocalDate startDate, LocalDate endDate, BigDecimal pricePaid) {
        this.cinemaId = cinemaId;
        this.adStatus = adStatus;
        this.startDate = startDate;
        this.endDate = endDate;
        this.pricePaid = pricePaid;
    }

    private void validate(){
        LocalDate today = LocalDate.now();
        if (startDate.isBefore(today)) {
            throw new InvalidPropertyEntityDomain("La fecha de inicio no puede ser menor a la fecha actual.");
        }

        if (startDate.isAfter(endDate)) {
            throw new InvalidPropertyEntityDomain("La fecha de inicio no puede ser mayor que la fecha de finalización.");
        }
    }

    // funcion para calcular la duracion en dias entre startDate y endDate
    public void calculateDurationDays() {
        this.durationDays = (int) (endDate.toEpochDay() - startDate.toEpochDay()) + 1 ;
    }

}
