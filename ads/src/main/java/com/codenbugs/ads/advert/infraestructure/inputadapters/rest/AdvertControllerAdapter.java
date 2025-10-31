package com.codenbugs.ads.advert.infraestructure.inputadapters.rest;

import com.codenbugs.ads.advert.application.inputports.*;
import com.codenbugs.ads.advert.application.usecases.createad.CreateAdDto;
import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.advert.infraestructure.inputadapters.rest.dto.AdsCreateRequest;
import com.codenbugs.ads.advert.infraestructure.inputadapters.rest.dto.AdsCreatedResponse;
import com.codenbugs.ads.advert.infraestructure.inputadapters.rest.dto.RetryPaymentRequest;
import com.codenbugs.ads.common.infrastructure.annotation.WebAdapter;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Tag(name = "Ads", description = "Operaciones relacionadas con los anuncios")
@RestController
@RequestMapping("v1/ads")
@WebAdapter
@RequiredArgsConstructor
public class AdvertControllerAdapter {

    private final CreateAdInputPort createAdInputPort;
    private final FindingAdByIdInputPort findingAdByIdInputPort;
    private final FindingAdByAdvertiserInputPort findingAdByAdvertiserInputPort;
    private final DisactiveInputPort disactiveInputPort;
    private final FindAllInputPort findAllInputPort;
    private final FindAllActiveInputPort findAllActiveInputPort;
    private final RetryPaymentInputPort retryPaymentInputPort;

    @Autowired
    public AdvertControllerAdapter(CreateAdInputPort createAdInputPort,FindingAdByAdvertiserInputPort findingAdByAdvertiserInputPort,FindingAdByIdInputPort findingAdByIdInputPort,
                                   DisactiveInputPort disactiveInputPort, FindAllInputPort findAllInputPort, FindAllActiveInputPort findAllActiveInputPort, RetryPaymentInputPort retryPaymentInputPort) {
        this.createAdInputPort = createAdInputPort;
        this.findingAdByAdvertiserInputPort = findingAdByAdvertiserInputPort;
        this.findingAdByIdInputPort = findingAdByIdInputPort;
        this.disactiveInputPort = disactiveInputPort;
        this.findAllInputPort = findAllInputPort;
        this.findAllActiveInputPort = findAllActiveInputPort;
        this.retryPaymentInputPort = retryPaymentInputPort;
    }


    @Operation(
            summary = "Registrar nuevo anuncio",
            description = "Devuelve la información del anuncio correspondiente."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Anuncio creado"),
            @ApiResponse(responseCode = "404", description = "Anuncio no creado")
    })
    @PostMapping
    @Transactional
    public ResponseEntity<AdsCreatedResponse> createAdvert(@RequestBody AdsCreateRequest createRequest) {
        CreateAdDto objectAdaptedFromRestToDomain = createRequest.toDomain();

        AdsDomainEntity newAd = createAdInputPort.create(objectAdaptedFromRestToDomain);

        AdsCreatedResponse response = AdsCreatedResponse.fromDomain(newAd);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @Operation(
            summary = "Busca el anuncio",
            description = "Devuelve el anuncio si existe."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Anuncio encontrado"),
            @ApiResponse(responseCode = "404", description = "Anuncio no encontrado")
    })
    @GetMapping("/{id}")
    @Transactional
    public ResponseEntity<List<AdsCreatedResponse>> getAdvertById(@PathVariable String id) {
        List<AdsDomainEntity> ads = findingAdByIdInputPort.findAdById(UUID.fromString(id));

        List<AdsCreatedResponse> response = ads.stream()
                .map(AdsCreatedResponse::fromDomain)
                .toList();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Operation(
            summary = "Busca el anuncio / anuncios por anunciante",
            description = "Devuelve el anuncio si existe."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Anuncios encontrados"),
            @ApiResponse(responseCode = "404", description = "Anuncios no encontrados")
    })
    @GetMapping("/advertiser/{id}")
    @Transactional
    public ResponseEntity<List<AdsCreatedResponse>> getAdvertByAdvertiserId(@PathVariable String id) {
        List<AdsDomainEntity> ads = findingAdByAdvertiserInputPort.findAdByAdvertiser(UUID.fromString(id));

        List<AdsCreatedResponse> response = ads.stream()
                .map(AdsCreatedResponse::fromDomain)
                .toList();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Operation(
            summary = "Cambia el estado a expirado",
            description = "Devuelve el anuncio si existe, y actualizado."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Anuncio encontrado y actualizado"),
            @ApiResponse(responseCode = "404", description = "Anuncio no encontrado")
    })
    @PutMapping("/expired/{id}")
    @Transactional
    public ResponseEntity<AdsCreatedResponse> expiredAd(@PathVariable String id) {
        AdsDomainEntity ad = disactiveInputPort.disactiveAd(UUID.fromString(id));

        return ResponseEntity.status(HttpStatus.OK).body(AdsCreatedResponse.fromDomain(ad));
    }

    @Operation(
            summary = "Obtener todos los anuncios",
            description = "Devuelve los anuncios si existen."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Anuncios encontrados"),
            @ApiResponse(responseCode = "404", description = "Anuncios no encontrados")
    })
    @GetMapping("")
    @Transactional
    public ResponseEntity<List<AdsCreatedResponse>> getAllAds() {
        List<AdsDomainEntity> ads = findAllInputPort.findAll();

        List<AdsCreatedResponse> response = ads.stream()
                .map(AdsCreatedResponse::fromDomain)
                .toList();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @Operation(
            summary = "Obtener todos los anuncios activos (para mostrar)",
            description = "Devuelve los anuncios si existen."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Anuncios encontrados"),
            @ApiResponse(responseCode = "404", description = "Anuncios no encontrados")
    })
    @GetMapping("/active")
    @Transactional
    public ResponseEntity<List<AdsCreatedResponse>> getAllAdsActive() {
        List<AdsDomainEntity> ads = findAllActiveInputPort.findAllActive();

        List<AdsCreatedResponse> response = ads.stream()
                .map(AdsCreatedResponse::fromDomain)
                .toList();

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

    @PutMapping("/{id}/retry-payment")
    @Transactional
    public ResponseEntity<AdsCreatedResponse> retryPayment(
            @PathVariable String id,
            @RequestBody
            RetryPaymentRequest request) {

        AdsDomainEntity ad = retryPaymentInputPort.retryPayment(
                UUID.fromString(id),
                request.getWalletId()
        );

        AdsCreatedResponse response = AdsCreatedResponse.fromDomain(ad);

        return ResponseEntity.status(HttpStatus.OK).body(response);
    }

}
