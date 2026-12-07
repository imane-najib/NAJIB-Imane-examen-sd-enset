package stage.ifm.virementservice.query.handlers;

import lombok.extern.slf4j.Slf4j;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.axonframework.queryhandling.QueryUpdateEmitter;
import org.springframework.stereotype.Component;
import stage.ifm.virementservice.events.VirementCreatedEvent;
import stage.ifm.virementservice.query.entities.Virement;
import stage.ifm.virementservice.query.model.Beneficiary;
import stage.ifm.virementservice.query.openfeign.BeneficiaryRestClient;
import stage.ifm.virementservice.query.repositories.VirementRepository;


@Slf4j
@Component

public class VirementEventHandler {
    private VirementRepository virementRepository;

    private QueryUpdateEmitter queryUpdateEmitter;

    public VirementEventHandler(VirementRepository virementRepository, QueryUpdateEmitter queryUpdateEmitter) {
        this.virementRepository = virementRepository;
        this.queryUpdateEmitter = queryUpdateEmitter;
    }

    @EventHandler
    public void on(VirementCreatedEvent event, EventMessage eventMessage) {
        log.info("================== Query Side VirementCreatedEvent Received =========================");

        Virement virement = Virement
                .builder()
                .Virement_id(event.getVirement_id())
                .beneficiaireId(event.getBeneficiaireId())
                .ribSource(event.getRibSource())
                .montant(event.getMontant())
                .description(event.getDescription())
                .date(event.getDate())
                .typeVire(event.getTypeVire())
                .etatV(event.getEtatV())
                .build();

        virementRepository.save(virement);
    }


}
