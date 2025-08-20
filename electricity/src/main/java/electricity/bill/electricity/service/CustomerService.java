package electricity.bill.electricity.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import electricity.bill.electricity.model.CustomerModel;
import electricity.bill.electricity.repo.CustomerRepo;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepo customerRepo;

    public CustomerModel saveCustomer(CustomerModel customer) {
        return customerRepo.save(customer);
    }

    public List<CustomerModel> getAllCustomers() {
        return customerRepo.findAll();
    }

    public CustomerModel getCustomerById(Long id) {
        return customerRepo.findById(id).orElse(null);
    }

    public void deleteCustomer(Long id) {
        customerRepo.deleteById(id);
    }

    // Sample electricity bill calculation (simple rate per unit)
    public double calculateBill(double unitsConsumed) {
        double ratePerUnit = 5.50;
        return unitsConsumed * ratePerUnit;
    }
}
