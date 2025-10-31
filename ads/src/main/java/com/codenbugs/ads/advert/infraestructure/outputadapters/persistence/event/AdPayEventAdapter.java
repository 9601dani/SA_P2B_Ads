package com.codenbugs.ads.advert.infraestructure.outputadapters.persistence.event;

import com.codenbugs.ads.advert.application.outputports.events.PayAdEventPort;
import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.common.infrastructure.exception.NotificationSendException;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AdPayEventAdapter implements PayAdEventPort {
    private final AmqpTemplate amqpTemplate;
    private final Environment env;

    private String exchange;
    private String routingKey;

    @PostConstruct
    public void init() {
        this.exchange = env.getProperty("rabbitmq.exchange", "ad.exchange");
        this.routingKey = env.getProperty("rabbitmq.routing.ad_created", "ad.created");
    }

    @Override
    public void payAdEvent(AdsDomainEntity entity, UUID idAd) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("walletId", entity.getWalletId());
        payload.put("amount", entity.getTotalCost());
        payload.put("typeTransaction", "debit_ad");
        payload.put("adId", entity.getId());
        payload.put("createEventPayment", true);

        try {
            amqpTemplate.convertAndSend(exchange, routingKey, payload);
        } catch (Exception e) {
            throw new NotificationSendException("Error al enviar evento de pago del anuncio.");
        }
    }
}
