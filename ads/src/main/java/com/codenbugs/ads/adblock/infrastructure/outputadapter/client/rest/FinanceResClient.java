package com.codenbugs.ads.adblock.infrastructure.outputadapter.client.rest;

import com.codenbugs.ads.adblock.infrastructure.outputadapter.client.dto.GlobalCostCinemaResponseDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;


@FeignClient(name = "finance", url = "${client.services.finance}/api/wallet-payments")
public interface FinanceResClient {

    @GetMapping("/v1/global-configs/ads/cost-per-day")
    GlobalCostCinemaResponseDto getGlobalCostPerDayAds();
}
