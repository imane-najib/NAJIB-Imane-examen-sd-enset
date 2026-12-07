package stage.ifm.virementservice.commands.dtos;

import stage.ifm.virementservice.enums.EtatV;
import stage.ifm.virementservice.enums.TypeVire;

import java.util.Date;

public record UpdateVirementRequestDTO(String virementId, EtatV etatV) {
}
