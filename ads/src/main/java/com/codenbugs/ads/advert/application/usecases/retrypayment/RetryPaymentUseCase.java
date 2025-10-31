package com.codenbugs.ads.advert.application.usecases.retrypayment;

import com.codenbugs.ads.advert.application.inputports.FindingAdByIdInputPort;
import com.codenbugs.ads.advert.application.inputports.RetryPaymentInputPort;
import com.codenbugs.ads.advert.application.outputports.events.PayAdEventPort;
import com.codenbugs.ads.advert.application.outputports.persistence.FindingAdByIdOutputPort;
import com.codenbugs.ads.advert.application.outputports.persistence.StoringAdOutputPort;
import com.codenbugs.ads.advert.domain.enums.AdsDomainEntity;
import com.codenbugs.ads.advert.domain.enums.AdsStatus;
import com.codenbugs.ads.common.application.annotations.UseCase;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.UUID;

@UseCase
public class RetryPaymentUseCase implements RetryPaymentInputPort {

    private final FindingAdByIdOutputPort findingAdByIdOutputPort;
    private final PayAdEventPort payAdEventPort;
    private final StoringAdOutputPort storingAdOutputPort;

    @Autowired
    public RetryPaymentUseCase(FindingAdByIdOutputPort findingAdByIdOutputPort, PayAdEventPort payAdEventPort,
                               StoringAdOutputPort storingAdOutputPort) {
        this.findingAdByIdOutputPort = findingAdByIdOutputPort;
        this.payAdEventPort = payAdEventPort;
        this.storingAdOutputPort = storingAdOutputPort;
    }


    @Override
    public AdsDomainEntity retryPayment(UUID id, UUID walletId) {
        AdsDomainEntity ad = this.findingAdByIdOutputPort.findingAdsById(id).getFirst();

        ad.setStatus(AdsStatus.PENDING_PAYMENT);
        AdsDomainEntity putAd = this.storingAdOutputPort.save(ad);

        putAd.setWalletId(walletId);

        try {
            payAdEventPort.payAdEvent(putAd, putAd.getId());
        } catch (Exception e) {
            // Si falla el envío del evento, dejamos el anuncio pendiente o manejamos error
            System.err.println("Error enviando evento de pago: " + e.getMessage());
        }

        return putAd;
    }
}
