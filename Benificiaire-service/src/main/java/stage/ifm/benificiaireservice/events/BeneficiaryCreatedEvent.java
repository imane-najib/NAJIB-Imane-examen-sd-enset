package stage.ifm.benificiaireservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import stage.ifm.benificiaireservice.commands.enums.TypeBe;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class BeneficiaryCreatedEvent {
    private String Benificiaryid;
    private String nom;
    private String prenom;
    private String RIB;
    private TypeBe type;
}
