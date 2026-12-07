package stage.ifm.benificiaireservice.query.handlers;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Component;
import stage.ifm.benificiaireservice.events.BeneficiaryCreatedEvent;
import stage.ifm.benificiaireservice.query.entities.Beneficiary;
import stage.ifm.benificiaireservice.query.repositories.BeneficiaryRepository;


@Slf4j
@Component

public class BeneficiaryEventHandler {
    private BeneficiaryRepository beneficiaryRepository;


    private QueryUpdateEmitter queryUpdateEmitter;

    public BeneficiaryEventHandler(BeneficiaryRepository beneficiaryRepository, QueryUpdateEmitter queryUpdateEmitter) {
        this.beneficiaryRepository = beneficiaryRepository;
        this.queryUpdateEmitter = queryUpdateEmitter;
    }

    @EventHandler
    public void on(BeneficiaryCreatedEvent event, EventMessage eventMessage) {
        log.info("================== Query Side AccountCreatedEvent Received =========================");
        Beneficiary beneficiary = Beneficiary
                .builder()
                .Benificiaryid(event.getBenificiaryid())
                .nom(event.getNom())
                .prenom(event.getPrenom())
                .RIB(event.getRIB())
                .type(event.getType())
                .build();
        beneficiaryRepository.save(beneficiary);
    }


}
