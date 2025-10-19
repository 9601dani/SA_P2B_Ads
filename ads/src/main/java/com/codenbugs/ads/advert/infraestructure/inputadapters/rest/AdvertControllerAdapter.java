package com.codenbugs.ads.advert.infraestructure.inputadapters.rest;

import com.codenbugs.ads.common.infrastructure.annotation.WebAdapter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Ads", description = "Operaciones relacionadas con los anuncios")
@RestController
@RequestMapping("v1/ads")
@WebAdapter
@RequiredArgsConstructor
public class AdvertControllerAdapter {
    @GetMapping
    public ResponseEntity<String> getAllAds() {
        return ResponseEntity.ok("Listado de anuncios");
    }
}
