package stage.ifm.virementservice.query.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Transient;
import lombok.*;
import stage.ifm.virementservice.enums.EtatV;
import stage.ifm.virementservice.enums.TypeVire;
import stage.ifm.virementservice.query.model.Beneficiary;

import java.util.Date;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Virement {
    @Id
    private String Virement_id;
    private String beneficiaireId;
    private String ribSource;
    private Double montant;
    private String description;
    private Date date;
    private TypeVire typeVire;
    private EtatV etatV;
    @Transient
    private Beneficiary beneficiary;

}
