package stage.ifm.virementservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import stage.ifm.virementservice.enums.EtatV;
import stage.ifm.virementservice.enums.TypeVire;

import java.util.Date;


@Getter @AllArgsConstructor
public class UpdateVirementStatusCommand {
    @TargetAggregateIdentifier
    private String Virement_id;
    private EtatV NouvelleetatV;
}
