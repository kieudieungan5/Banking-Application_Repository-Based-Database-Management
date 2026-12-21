package vn.bank.controllers;

import org.springframework.web.bind.annotation.*;
import vn.bank.datas.CustomerServiceResult;
import vn.bank.services.CustomerService;

/**
 * This class handles HTTP requests about customer.
 */

@CrossOrigin(origins = "http://localhost:63342") //Allow Origin "http://localhost:63342" from browser read response
@RestController
@RequestMapping("/api/customer")
public class CustomerController {

    /**
     * Object provides customer-related service.
     */
    private final CustomerService customerService;

    /**
     * Construct an CustomerController.
     *
     * @param customerService Object CustomerService
     */
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    /**
     * Handle customer search requests with HTTP method GET & URL parameter "action=searchByAccount".
     * Example: GET /api/customer?action=searchByAccount&accountNumber=123456
     *
     * @param accountNumber Number of account
     * @return CustomerServiceResult Object contains result
     */

    @GetMapping(params = "action=searchByAccount")
    public CustomerServiceResult searchCustomerByAccount(
            @RequestParam String accountNumber) {

        return customerService.getCustomerByAccountNumber(accountNumber);

    }

    /**
     * Handle customer search requests with HTTP method GET & URL parameter "action=searchById".
     * Example: GET /api/customer?action=searchById&customerId=123456789123
     *
     * @param customerId ID of customer
     * @return CustomerServiceResult Object contains result
     */

    @GetMapping(params = "action=searchById")
    public CustomerServiceResult searchCustomerById(
            @RequestParam String customerId
    ) {

        return customerService.getCustomerByCustomerId(customerId);

    }

    /**
     * Handle customer create requests with HTTP method POST & URL parameter "action=create".
     * Example: GET /api/customer?action=create&customerId=123456789123&name=Nga
     *
     * @param customerId ID of customer
     * @param customerName Name of customer
     * @return CustomerServiceResult Object contains result
     */

    @PostMapping(params = "action=create")
    public CustomerServiceResult createCustomer(
            @RequestParam String customerId,
            @RequestParam String customerName
    ) {

        return customerService.createCustomer(customerId, customerName);

    }

}
