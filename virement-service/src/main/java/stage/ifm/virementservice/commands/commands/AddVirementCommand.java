package stage.ifm.virementservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import stage.ifm.virementservice.enums.EtatV;
import stage.ifm.virementservice.enums.TypeVire;

import java.util.Date;


@Getter @AllArgsConstructor
public class AddVirementCommand {
    @TargetAggregateIdentifier
    private String Virement_id;
    private String beneficiaireId;
    private String ribSource;
    private Double montant;
    private String description;
    private Date date;
    private TypeVire typeVire;
    private EtatV etatV;
}
