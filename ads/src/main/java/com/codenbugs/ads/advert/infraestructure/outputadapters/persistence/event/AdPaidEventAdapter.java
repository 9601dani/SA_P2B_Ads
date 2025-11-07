package com.codenbugs.ads.advert.infraestructure.outputadapters.persistence.event;

import com.codenbugs.ads.advert.application.outputports.events.AdPaidEventPort;
import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.common.infrastructure.exception.NotificationSendException;
import org.springframework.core.env.Environment;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class AdPaidEventAdapter implements AdPaidEventPort {

    private final AmqpTemplate amqpTemplate;
    private final Environment env;

    private String exchange;
    private String routingKey;

    @PostConstruct
    public void init() {
        this.exchange = env.getProperty("rabbitmq.exchange.ad", "ad.exchange");
        this.routingKey = env.getProperty("rabbitmq.routing.ad_paid", "ad.paid");
    }

    @Override
    public void publishAdPaidEvent(AdsDomainEntity ad) {
        Map<String, Object> event = new HashMap<>();

        Map<String, Object> data = new HashMap<>();
        data.put("adId", ad.getId());
        data.put("advertiserId", ad.getAdvertiserId());
        data.put("adType", ad.getAdType().name());
        data.put("status", ad.getStatus().name());
        data.put("totalCost", ad.getTotalCost());
        data.put("startDate", ad.getStartDate().toString());
        data.put("endDate", ad.getEndDate().toString());

        event.put("event", "ad.paid");
        event.put("timestamp", Instant.now().toString());
        event.put("data", data);

        try {
            amqpTemplate.convertAndSend(exchange, routingKey, event);
            System.out.println("vento de Reporte publicado correctamente para el anuncio " + ad.getId());
        } catch (Exception e) {
            System.err.println("Error enviando evento 'ad.paid': " + e.getMessage());
            throw new NotificationSendException("Error al publicar evento ad.paid");
        }
    }
}