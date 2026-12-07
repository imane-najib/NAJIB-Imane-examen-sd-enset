package stage.ifm.virementservice.query.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import stage.ifm.virementservice.query.entities.Virement;


public interface VirementRepository extends JpaRepository<Virement, String> {
}
