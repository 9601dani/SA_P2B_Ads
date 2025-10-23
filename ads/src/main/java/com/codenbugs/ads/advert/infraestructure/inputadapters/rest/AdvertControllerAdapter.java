package com.codenbugs.ads.advert.infraestructure.inputadapters.rest;

import com.codenbugs.ads.advert.application.inputports.CreateAdInputPort;
import com.codenbugs.ads.advert.application.inputports.FindingAdByAdvertiserInputPort;
import com.codenbugs.ads.advert.application.inputports.FindingAdByIdInputPort;
import com.codenbugs.ads.advert.application.usecases.createad.CreateAdDto;
import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.advert.infraestructure.inputadapters.rest.dto.AdsCreateRequest;
import com.codenbugs.ads.advert.infraestructure.inputadapters.rest.dto.AdsCreatedResponse;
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

@Tag(name = "Ads", description = "Operaciones relacionadas con los anuncios")
@RestController
@RequestMapping("v1/ads")
@WebAdapter
@RequiredArgsConstructor
public class AdvertControllerAdapter {

    private final CreateAdInputPort createAdInputPort;
    private final FindingAdByIdInputPort findingAdByIdInputPort;
    private final FindingAdByAdvertiserInputPort findingAdByAdvertiserInputPort;

    @Autowired
    public AdvertControllerAdapter(CreateAdInputPort createAdInputPort,FindingAdByAdvertiserInputPort findingAdByAdvertiserInputPort,FindingAdByIdInputPort findingAdByIdInputPort) {
        this.createAdInputPort = createAdInputPort;
        this.findingAdByAdvertiserInputPort = findingAdByAdvertiserInputPort;
        this.findingAdByIdInputPort = findingAdByIdInputPort;
    }

    @GetMapping
    public ResponseEntity<String> getAllAds() {
        return ResponseEntity.ok("Listado de anuncios");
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
}
