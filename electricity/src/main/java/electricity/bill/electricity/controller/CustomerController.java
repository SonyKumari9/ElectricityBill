package electricity.bill.electricity.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import electricity.bill.electricity.model.BillModel;
import electricity.bill.electricity.model.CustomerModel;
import electricity.bill.electricity.service.BillService;
import electricity.bill.electricity.service.CustomerService;

@RestController
@RequestMapping("/api/electricity")
@CrossOrigin(origins = "*")
public class CustomerController {

    @Autowired
    private CustomerService customerService;
    
    @Autowired
    private BillService billService;

    // Submit customer form
    @PostMapping("/submit")
    public CustomerModel submitCustomerForm(@RequestBody CustomerModel customer) {
        return customerService.saveCustomer(customer);
    }

    // View all customer data
    @GetMapping("/customers")
    public List<CustomerModel> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    // Get customer by ID
    @GetMapping("/customer/{id}")
    public CustomerModel getCustomerById(@PathVariable Long id) {
        return customerService.getCustomerById(id);
    }

    // Delete customer by ID
    @DeleteMapping("/customer/{id}")
    public String deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
        return "Customer deleted successfully.";
    }
    
    
    // Calculate bill for units
    @GetMapping("/calculate-bill/{units}")
    public Map<String, Object> calculateBill(@PathVariable double units) {
        double amount = customerService.calculateBill(units);
        return Map.of("units", units, "amount", amount);
    }

    
    
 // Save Bill
    @PostMapping("/save-bill")
    public BillModel saveBill(@RequestBody BillModel bill) {
        return billService.saveBill(bill);
    }

    // Get all bills
    @GetMapping("/bills")
    public List<BillModel> getAllBills() {
        return billService.getAllBills();
    }

    // Get bill by ID
    @GetMapping("/bill/{id}")
    public BillModel getBillById(@PathVariable Long id) {
        return billService.getBillById(id);
    }


   

}
