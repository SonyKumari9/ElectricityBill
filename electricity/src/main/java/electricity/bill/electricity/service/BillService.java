package electricity.bill.electricity.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import electricity.bill.electricity.model.BillModel;
import electricity.bill.electricity.repo.BillRepository;

@Service
public class BillService {
	
	@Autowired
    private BillRepository billRepository;

    public BillModel saveBill(BillModel bill) {
        return billRepository.save(bill);
    }

    public List<BillModel> getAllBills() {
        return billRepository.findAll();
    }

    public BillModel getBillById(Long id) {
        return billRepository.findById(id).orElse(null);
    }

}
