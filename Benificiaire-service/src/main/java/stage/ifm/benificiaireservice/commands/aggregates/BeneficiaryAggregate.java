package stage.ifm.benificiaireservice.commands.aggregates;

import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;
import stage.ifm.benificiaireservice.commands.commands.AddBeneficiaryCommand;
import stage.ifm.benificiaireservice.commands.enums.TypeBe;
import stage.ifm.benificiaireservice.events.BeneficiaryCreatedEvent;;

@Aggregate
public class BeneficiaryAggregate {
    @AggregateIdentifier
    private String Benificiaryid;
    private String nom;
    private String prenom;
    private String RIB;
    private TypeBe type;

    public BeneficiaryAggregate() {}

    @CommandHandler
    public BeneficiaryAggregate(AddBeneficiaryCommand command){
        AggregateLifecycle.apply(new BeneficiaryCreatedEvent(
                command.getBenificiaryid(),
                command.getNom(),
                command.getPrenom(),
                command.getRIB(),
                command.getType()
        ));
    }

    @EventSourcingHandler
    public void on(BeneficiaryCreatedEvent event){
        this.Benificiaryid = event.getBenificiaryid();
        this.nom = event.getNom();
        this.prenom = event.getPrenom();
        this.RIB = event.getRIB();
        this.type = event.getType();
    }
}
