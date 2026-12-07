package stage.ifm.benificiaireservice.query.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import stage.ifm.benificiaireservice.query.entities.Beneficiary;


public interface BeneficiaryRepository extends JpaRepository<Beneficiary, String> {
}
