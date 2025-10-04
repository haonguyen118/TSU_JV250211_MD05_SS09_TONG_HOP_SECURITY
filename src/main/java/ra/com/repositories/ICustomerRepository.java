package ra.com.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.com.model.entity.Customer;

import java.util.List;
import java.util.Optional;

public interface ICustomerRepository extends JpaRepository<Customer, Long> {
    Optional<Customer> findByEmail(String email);



}
