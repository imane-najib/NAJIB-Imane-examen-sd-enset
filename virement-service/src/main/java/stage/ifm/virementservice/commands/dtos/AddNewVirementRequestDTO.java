package stage.ifm.benificiaireservice.commands.dtos;

import stage.ifm.benificiaireservice.enums.TypeBe;

public record AddNewBeneficiaryRequestDTO(String nom, String prenom, String RIB, TypeBe type) {
}
