package electricity.bill.electricity.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import electricity.bill.electricity.model.CustomerModel;

@Repository
public interface CustomerRepo extends JpaRepository<CustomerModel, Long> {

}
