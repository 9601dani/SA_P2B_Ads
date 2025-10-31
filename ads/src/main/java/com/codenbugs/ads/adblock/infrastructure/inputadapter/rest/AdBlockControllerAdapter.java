package com.codenbugs.ads.adblock.infrastructure.inputadapter.rest;

import com.codenbugs.ads.adblock.application.ports.input.CreatingAdBlockInputPort;
import com.codenbugs.ads.adblock.application.ports.input.FindAdBlockTopActiveByCinemaIdInputPort;
import com.codenbugs.ads.adblock.application.ports.input.FindAllByCinemaIdInputPort;
import com.codenbugs.ads.adblock.application.ports.input.UpdatingStateByIdInputPort;
import com.codenbugs.ads.adblock.application.usecase.update.UpdateStateCaseDto;
import com.codenbugs.ads.adblock.domain.AdBlockDomainEntity;
import com.codenbugs.ads.adblock.infrastructure.inputadapter.dto.AdBlockResponseDto;
import com.codenbugs.ads.adblock.infrastructure.inputadapter.dto.CreateAdBlockRequestDto;
import com.codenbugs.ads.adblock.infrastructure.inputadapter.mapper.AdBlockRestMapper;
import com.codenbugs.ads.common.infrastructure.annotation.WebAdapter;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("v1/ad-blocks")
@WebAdapter
@RequiredArgsConstructor
public class AdBlockControllerAdapter {

    private final CreatingAdBlockInputPort creatingAdBlockInputPort;
    private final UpdatingStateByIdInputPort updatingStateByIdInputPort;
    private final FindAdBlockTopActiveByCinemaIdInputPort findAdBlockTopActiveByCinemaIdInputPort;
    private final FindAllByCinemaIdInputPort findAllByCinemaIdInputPort;
    private final AdBlockRestMapper adBlockRestMapper;

    @PostMapping
    @Transactional
    public ResponseEntity<Void> createAdBlock(@RequestBody @Valid CreateAdBlockRequestDto dto) {
        creatingAdBlockInputPort.createAdBlock(dto.toCaseDto());
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PutMapping("/state/{id}")
    @Transactional
    public ResponseEntity<Void> updateStateById(@RequestBody @Valid UpdateStateCaseDto updateStateCaseDto, @PathVariable UUID id) {
        updatingStateByIdInputPort.updateStateById(updateStateCaseDto, true);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/top-active/cinema/{cinemaId}")
    public ResponseEntity<AdBlockResponseDto> findAdBlockTopActiveByCinemaId(@PathVariable UUID cinemaId){
        AdBlockDomainEntity adBlockContent = findAdBlockTopActiveByCinemaIdInputPort.findTopByCinemaId(cinemaId);
        return ResponseEntity.ok(adBlockRestMapper.toResponse(adBlockContent));
    }

    @GetMapping("/cinema/{cinemaId}")
    public ResponseEntity<List<AdBlockResponseDto>> findAllByCinemaId(@PathVariable UUID cinemaId){
        List<AdBlockResponseDto> adBlockContents = findAllByCinemaIdInputPort.findAllByCinemaId(cinemaId)
                .stream()
                .map(adBlockRestMapper::toResponse)
                .toList();
        return ResponseEntity.ok(adBlockContents);
    }

}
