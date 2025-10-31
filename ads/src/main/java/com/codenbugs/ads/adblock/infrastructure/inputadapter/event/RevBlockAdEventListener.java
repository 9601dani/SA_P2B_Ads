package com.codenbugs.ads.adblock.infrastructure.inputadapter.event;

import com.codenbugs.ads.adblock.application.ports.input.UpdatingStateByIdInputPort;
import com.codenbugs.ads.adblock.application.usecase.update.UpdateStateCaseDto;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class RevBlockAdEventListener {

    private final UpdatingStateByIdInputPort updatingStateByIdInputPort;


    @RabbitListener(queues = "${rabbitmq.queues.revBlockAd_created_notify}")
    public void handleNewShowTime(Map<String, Object> payload) {
        var idAdBlock = payload.get("adBlockId").toString();
        var state = payload.get("state").toString();
        boolean createEventPayment = Boolean.parseBoolean(payload.get("createEventPayment").toString());

        var dto = new UpdateStateCaseDto(
                UUID.fromString(idAdBlock),
                state,
                UUID.fromString(payload.get("walletId").toString())
        );

        try {
            updatingStateByIdInputPort.updateStateById(dto, createEventPayment);
        }catch (Exception e) {
            // TODO: manejar el error adecuadamente
        }
    }

}
