package stage.ifm.virementservice.commands.aggregates;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import stage.ifm.virementservice.commands.commands.AddVirementCommand;
import stage.ifm.virementservice.commands.commands.UpdateVirementStatusCommand;
import stage.ifm.virementservice.enums.EtatV;
import stage.ifm.virementservice.enums.TypeVire;
import stage.ifm.virementservice.events.VirementCreatedEvent;
import stage.ifm.virementservice.events.VirementStatusUpdatedEvent;

import java.util.Date;

@Aggregate
public class VirementAggregate {
    @AggregateIdentifier
    private String Virement_id;
    private String beneficiaireId;
    private String ribSource;
    private Double montant;
    private String description;
    private Date date;
    private TypeVire typeVire;
    private EtatV etatV;

    public VirementAggregate() {}

    private boolean verifierSolde(String rib, Double montant) {
        // J'ai donnée un solde pour la simulation
        Double soldeDisponible = 10000.;

        return soldeDisponible.compareTo(montant) >= 0;
    }
    @CommandHandler
    public VirementAggregate(AddVirementCommand command){

        if (command.getMontant() <= 100) {
            throw new IllegalArgumentException(
                    "Le montant doit être strictement supérieur à 100 DH");
        }


        if (!verifierSolde(command.getRibSource(), command.getMontant())) {
            throw new IllegalArgumentException(
                    "Solde insuffisant pour effectuer le virement");
        }

        AggregateLifecycle.apply(new VirementCreatedEvent(
                command.getVirement_id(),
                command.getBeneficiaireId(),
                command.getRibSource(),
                command.getMontant(),
                command.getDescription(),
                command.getDate(),
                command.getTypeVire(),
                command.getEtatV()
        ));
    }

    @EventSourcingHandler
    public void on(VirementCreatedEvent event){
        this.Virement_id = event.getVirement_id();
        this.beneficiaireId = event.getBeneficiaireId();
        this.ribSource = event.getRibSource();
        this.montant = event.getMontant();
        this.description = event.getDescription();
        this.date = event.getDate();
        this.typeVire = event.getTypeVire();
        this.etatV = event.getEtatV();
    }

    @CommandHandler
    public void handle(UpdateVirementStatusCommand command) {

        EtatV nouvelEtat = command.getNouvelleetatV();

        boolean transitionAutorisee = false;

        switch (this.etatV.toString()) {

            case "PENDING":
                transitionAutorisee =
                        nouvelEtat.equals("EXECUTED")
                                || nouvelEtat.equals("REJECTED")
                                || nouvelEtat.equals("CANCELED");
                break;

            case "EXECUTED":
            case "REJECTED":
            case "CANCELED":
                transitionAutorisee = false;
                break;
        }

        if (!transitionAutorisee) {
            throw new IllegalArgumentException(
                    "Transition interdite : " + this.etatV + " vers " + nouvelEtat);
        }

        AggregateLifecycle.apply(
                new VirementStatusUpdatedEvent(
                        this.Virement_id,
                        nouvelEtat

                )
        );
    }

    @EventSourcingHandler
    public void on(VirementStatusUpdatedEvent event) {

       this.etatV = event.getNouvelleetatV();
    }
}
