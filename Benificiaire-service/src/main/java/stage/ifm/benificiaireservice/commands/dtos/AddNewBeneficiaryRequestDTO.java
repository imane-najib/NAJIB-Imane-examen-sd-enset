package stage.ifm.benificiaireservice.commands.dtos;

import stage.ifm.benificiaireservice.commands.enums.TypeBe;

public record AddNewBeneficiaryRequestDTO(String nom, String prenom, String RIB, TypeBe type) {
}
