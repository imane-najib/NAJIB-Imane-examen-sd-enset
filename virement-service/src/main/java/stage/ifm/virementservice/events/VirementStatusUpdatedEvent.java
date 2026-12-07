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
public class VirementStatusUpdatedEvent {
    private String Virement_id;
    private EtatV NouvelleetatV;
}
