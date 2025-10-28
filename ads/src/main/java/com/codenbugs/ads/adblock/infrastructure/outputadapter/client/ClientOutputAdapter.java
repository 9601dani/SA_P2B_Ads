package com.codenbugs.ads.adblock.infrastructure.outputadapter.client;

import com.codenbugs.ads.adblock.application.ports.output.FindingGlobalCostBlockAdOutputPort;
import com.codenbugs.ads.adblock.infrastructure.outputadapter.client.rest.FinanceResClient;
import com.codenbugs.ads.common.infrastructure.exception.ExternalServiceException;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class ClientOutputAdapter implements FindingGlobalCostBlockAdOutputPort {

    private final FinanceResClient financeResClient;

    @Override
    public BigDecimal findGlobalCostBlockAd() {
        try {
            return financeResClient.getGlobalCostPerDayAds().cost();
        }catch (FeignException e) {
            throw new ExternalServiceException("No se pudo obtener el costo para bloquo de anuncios.");
        }
    }
}
