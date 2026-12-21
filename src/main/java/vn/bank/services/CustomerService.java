package vn.bank.services;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import vn.bank.datas.CustomerServiceResult;
import vn.bank.entities.Customer;
import vn.bank.repositories.AccountRepository;
import vn.bank.repositories.CustomerRepository;

import java.util.Optional;

/**
 * This class offers business services for customer.
 * It holds a reference to CustomerRepository,
 * which provides methods for interacting with the database.
 * Use annotation @Service to mark this class as a Spring Bean, managed by Spring Container
 */

@Service
public class CustomerService {

    /**
     * Reference to CustomerRepository proxy
     */
    private final CustomerRepository customerRepository;

    /**
     * Reference to AccountRepository proxy
     */
    private final AccountRepository accountRepository;

    /**
     * Create a CustomerService
     *
     * @param customerRepository Reference to CustomerRepository proxy
     * @param accountRepository Reference to AccountRepository proxy
     */
    public CustomerService(CustomerRepository customerRepository, AccountRepository accountRepository) {
        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
    }

    /**
     * Return customer by account number
     *
     * @param accountNumber Number of account
     * @return CustomerServiceResult object contains result
     */
    public CustomerServiceResult getCustomerByAccountNumber(
            String accountNumber) {

        // Check input data
        if (accountNumber == null || accountNumber.isBlank()) {
            return new CustomerServiceResult(false,
                    "Account number must not be blank",
                    null);
        }

        // Call method find customer by account number
        try{

            Optional<Customer> customer = customerRepository.findByAccountNumber(accountNumber);
            if(customer.isEmpty()){
                return new CustomerServiceResult(false,
                        "No customer has this account",
                        null);
            }
            return new CustomerServiceResult(true,
                    "Get customer successfully",
                    customer.get());

        } catch (DataAccessException exc) {
            return new CustomerServiceResult(false,
                    "Cannot retrieve data from database",
                    null);
        }

    }

    /**
     * Return customer by ID
     *
     * @param customerId ID of customer
     * @return CustomerServiceResult object contains result
     */
    public CustomerServiceResult getCustomerByCustomerId(
            String customerId) {

        // Check input data
        if (customerId == null || customerId.isBlank()) {
            return new CustomerServiceResult(false,
                    "Customer ID must not be blank",
                    null);
        }

        // Call method find customer by ID
        try{

            Optional<Customer> customer = customerRepository.findById(customerId);
            if(customer.isEmpty()){
                return new CustomerServiceResult(false,
                        "This customer doesn't exist",
                        null);
            }
            return new CustomerServiceResult(true,
                    "Get customer successfully",
                    customer.get());

        } catch (DataAccessException exc) {
            return new CustomerServiceResult(false,
                    "Cannot retrieve data from database",
                    null);
        }

    }

    /**
     * Add new customer
     *
     * @param customerId ID of customer
     * @param name Name of customer
     * @return CustomerServiceResult object contains result
     */
    public CustomerServiceResult createCustomer(String customerId, String name) {

        // Check input data
        // ID must have 12 digit
        if (customerId == null || !customerId.matches("\\d{12}")) {
            return new CustomerServiceResult(false,
                    "Customer ID must have 12 digits",
                    null);
        }

        // Name must not be blank
        if (name == null || name.isBlank()) {
            return new CustomerServiceResult(false,
                    "Name of customer must not be blank",
                    null);
        }
        // Check whether customer already exits
        CustomerServiceResult result = getCustomerByCustomerId(customerId);
        if(result.getCustomer() != null) {
            return new CustomerServiceResult(false,
                    "Customer already exits",
                    null);
        }

        Customer customer = new Customer(customerId, name);

        // Call method add new customer to database
        try {
            customerRepository.save(customer);

            return new CustomerServiceResult(true,
                    "Add new customer successfully",
                    customer);
        } catch (DataAccessException exc) {
            return new CustomerServiceResult(false,
                    "Cannot retrieve data from database",
                    null);
        }

    }

}
