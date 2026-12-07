package stage.ifm.benificiaireservice.query.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;
import stage.ifm.benificiaireservice.enums.TypeBe;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Beneficiary {
    @Id
    private String Benificiaryid;
    private String nom;
    private String prenom;
    private String RIB;
    private TypeBe type;

}
