package stage.ifm.benificiaireservice.query.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {
    @Id
    private String customerId;
    private String nom;
    private String adresse;
    private String email;
    private String telephone;

}
