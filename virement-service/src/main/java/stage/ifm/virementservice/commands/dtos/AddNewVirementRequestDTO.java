package stage.ifm.virementservice.commands.dtos;

import stage.ifm.virementservice.enums.EtatV;
import stage.ifm.virementservice.enums.TypeVire;

import java.util.Date;

public record AddNewVirementRequestDTO(String beneficiaireId, String ribSource, Double montant, String description,
                                       Date date, TypeVire typeVire, EtatV etatV) {
}
