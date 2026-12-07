package stage.ifm.benificiaireservice.query.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import stage.ifm.customerservice.query.entities.Customer;

public interface CustomerRepository extends JpaRepository<Customer, String> {
}
