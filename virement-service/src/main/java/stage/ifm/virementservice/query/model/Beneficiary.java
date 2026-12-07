package stage.ifm.virementservice.query.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Beneficiary {
    private String Benificiaryid;
    private String nom;
    private String prenom;
    private String RIB;
    private TypeBe type;
}
