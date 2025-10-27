package com.codenbugs.ads.chargeperiod.infraestructure.inputadapters.rest;

import com.codenbugs.ads.chargeperiod.application.ports.input.*;
import com.codenbugs.ads.chargeperiod.application.useCase.update.UpdateChargeperiodDto;
import com.codenbugs.ads.chargeperiod.domain.ChargePeriodDomainEntity;
import com.codenbugs.ads.chargeperiod.infraestructure.inputadapters.dto.ChargePeriodResponseDto;
import com.codenbugs.ads.chargeperiod.infraestructure.inputadapters.dto.ChargePeriodResquestDto;
import com.codenbugs.ads.chargeperiod.infraestructure.inputadapters.mapper.ChargePeriodRestMapper;
import com.codenbugs.ads.common.infrastructure.annotation.WebAdapter;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("v1/charge-period")
@WebAdapter
@RequiredArgsConstructor
public class ChargePeriodControllerAdapter {
    private final ChargePeriodRestMapper chargePeriodRestMapper;
    private final FindingAllChargeperiodInPort findingAllChargeperiodInPort;
    private final FindingTextChargeperiodInPort findingTextChargeperiodInPort;
    private final FindingVideoChargeperiodInPort findingVideoChargeperiodInPort;
    private final FindingChargeperiodByIdInputPort findingChargeperiodByIdInputPort;
    private final UpdateChargeperiodInputPort updateChargeperiodInputPort;

    @GetMapping("/text")
    public ResponseEntity<ChargePeriodResponseDto> getChargePeriodPerDay() {
        ChargePeriodDomainEntity domainEntity = findingTextChargeperiodInPort.findingChargePeriod();
        return ResponseEntity.ok(chargePeriodRestMapper.toResponseDto(domainEntity));
    }

    @GetMapping("/text-image")
    public ResponseEntity<ChargePeriodResponseDto> getChargePeriodPerDayText() {
        ChargePeriodDomainEntity domainEntity = findingAllChargeperiodInPort.findingChargePeriod();
        return ResponseEntity.ok(chargePeriodRestMapper.toResponseDto(domainEntity));
    }

    @GetMapping("/video")
    public ResponseEntity<ChargePeriodResponseDto> getChargePeriodPerDayVideo() {
        ChargePeriodDomainEntity domainEntity = findingVideoChargeperiodInPort.findingChargePeriod();
        return ResponseEntity.ok(chargePeriodRestMapper.toResponseDto(domainEntity));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ChargePeriodResponseDto> findChargePeriodById(@PathVariable UUID id){
        ChargePeriodResponseDto globalCostCinemaResponseDto = chargePeriodRestMapper.toResponseDto(findingChargeperiodByIdInputPort.findingChargeperiodById(id));
        return ResponseEntity.ok(globalCostCinemaResponseDto);
    }

    @PutMapping("{id}")
    public ResponseEntity<ChargePeriodResponseDto> updateCinema(@PathVariable UUID id, @RequestBody @Valid ChargePeriodResquestDto chargePeriodResquestDto){

        UpdateChargeperiodDto updateCinemaDto = chargePeriodResquestDto.toUpdateDomain();
        ChargePeriodDomainEntity domain = updateChargeperiodInputPort.updateChargeperiod(id, updateCinemaDto);

        ChargePeriodResponseDto cinemaResponseDto = chargePeriodRestMapper.toResponseDto(domain);
        return ResponseEntity.status(HttpStatus.CREATED).body(cinemaResponseDto);
    }
}
