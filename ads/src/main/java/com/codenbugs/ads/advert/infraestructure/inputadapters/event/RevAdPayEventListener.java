package com.codenbugs.ads.advert.infraestructure.inputadapters.event;

import com.codenbugs.ads.advert.application.inputports.ChangeStatusInputPort;
import com.codenbugs.ads.advert.application.outputports.events.AdPaidEventPort;
import com.codenbugs.ads.advert.application.outputports.persistence.FindingAdByIdOutputPort;
import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.advert.domain.enums.AdsStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@Slf4j
@Component
@RequiredArgsConstructor
public class RevAdPayEventListener {

    private final ChangeStatusInputPort changeStatusInputPort;
    private final AdPaidEventPort adPaidEventPort;
    private final FindingAdByIdOutputPort findingAdByIdOutputPort;

    @Transactional
    @RabbitListener(queues = "${rabbitmq.queues.revAd_created_notify}")
    public void handleAdPaymentEvent(Map<String, Object> payload) {
        log.info("Evento RevAd recibido: {}", payload);
        log.info("Claves disponibles: {}", payload.keySet());

        try {
            var idAd = UUID.fromString(payload.get("adId").toString());
            var state = payload.get("state").toString();

            log.info("Procesando cambio de estado para adId: {}, nuevo estado: {}", idAd, state);

            AdsStatus newStatus = AdsStatus.valueOf(state.toUpperCase());
            changeStatusInputPort.changeStatus(idAd, newStatus);

            log.info("Estado cambiado exitosamente para adId: {} a {}", idAd, newStatus);

            if (newStatus == AdsStatus.ACTIVE) {
                // Buscar los anuncios con ese ID (debería ser solo uno)
                List<AdsDomainEntity> adsList = findingAdByIdOutputPort.findingAdsById(idAd);

                if (!adsList.isEmpty()) {
                    AdsDomainEntity adUpdated = adsList.get(0);
                    adPaidEventPort.publishAdPaidEvent(adUpdated);
                    log.info("Evento de Reporte publicado correctamente para el anuncio {}", idAd);
                } else {
                    log.warn("No se encontró ningún anuncio con ID {}", idAd);
                }
            }
        } catch (IllegalArgumentException e) {
            log.error("Estado no valido recibido: {}", payload.get("state"));
        } catch (Exception e) {
            log.error("Error al procesar evento de RevAd: {}", e.getMessage(), e);
        }
    }
}