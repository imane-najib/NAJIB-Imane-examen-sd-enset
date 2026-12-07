package stage.ifm.virementservice.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import stage.ifm.virementservice.enums.EtatV;
import stage.ifm.virementservice.enums.TypeVire;

import java.util.Date;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class VirementCreatedEvent {
    private String Virement_id;
    private String beneficiaireId;
    private String ribSource;
    private Double montant;
    private String description;
    private Date date;
    private TypeVire typeVire;
    private EtatV etatV;
}
