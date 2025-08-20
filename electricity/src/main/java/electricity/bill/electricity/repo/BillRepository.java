package electricity.bill.electricity.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import electricity.bill.electricity.model.BillModel;

@Repository
public interface BillRepository extends JpaRepository<BillModel, Long> {

}
