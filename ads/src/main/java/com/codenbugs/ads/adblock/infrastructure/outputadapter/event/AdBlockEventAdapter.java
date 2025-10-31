package com.codenbugs.ads.adblock.infrastructure.outputadapter.event;

import com.codenbugs.ads.adblock.application.ports.input.UpdatingStateByIdInputPort;
import com.codenbugs.ads.adblock.application.ports.output.PayBlockAdEventPort;
import com.codenbugs.ads.adblock.application.usecase.update.UpdateStateCaseDto;
import com.codenbugs.ads.adblock.domain.AdBlockDomainEntity;
import com.codenbugs.ads.common.infrastructure.exception.NotificationSendException;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.stereotype.Service;
import org.springframework.core.env.Environment;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;


@Service
@RequiredArgsConstructor
public class AdBlockEventAdapter implements PayBlockAdEventPort {

    private final AmqpTemplate amqpTemplate;
    private final Environment env;

    private String exchange;
    private String routingKey;

    @PostConstruct
    public void init() {
        this.exchange = env.getProperty("rabbitmq.exchange", "blockAd.exchange");
        this.routingKey = env.getProperty("rabbitmq.routing.blockAd_created", "blockAd.created");
    }

    @Override
    public void payBlockAdEvent(AdBlockDomainEntity entity, UUID idAdBlock) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("walletId", entity.getWalletId());
        payload.put("amount", entity.getPricePaid());
        payload.put("typeTransaction", "debit_ad_block");
        payload.put("adBlockId", idAdBlock);
        try {
            amqpTemplate.convertAndSend(exchange, routingKey, payload);
        } catch (Exception e) {
            throw  new NotificationSendException("Error al realizar el pago del bloque de publicidad.");
        }
    }
}
