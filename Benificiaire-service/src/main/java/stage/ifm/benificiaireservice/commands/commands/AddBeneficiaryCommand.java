package stage.ifm.benificiaireservice.commands.commands;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.axonframework.modelling.command.TargetAggregateIdentifier;
import stage.ifm.benificiaireservice.commands.enums.TypeBe;

@Getter @AllArgsConstructor
public class AddBeneficiaryCommand {
    @TargetAggregateIdentifier
    private String Benificiaryid;
    private String nom;
    private String prenom;
    private String RIB;
    private TypeBe type;
}
