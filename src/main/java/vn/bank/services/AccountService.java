package vn.bank.services;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import vn.bank.datas.AccountServiceResult;
import vn.bank.entities.Account;
import vn.bank.repositories.AccountRepository;
import vn.bank.repositories.CustomerRepository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * This class offers business services fors accounts.
 * It holds a reference to AccountRepository,
 * which provides methods for interacting with the database.
 * Use annotation @Service to mark this class as a Spring Bean, managed by Spring Container
 */

@Service
public class AccountService {

    /**
     * Reference to AccountRepository proxy
     */
    private final AccountRepository accountRepository;

    /**
     * Reference to CustomerRepository proxy
     */
    private final CustomerRepository customerRepository;

    /**
     * Create an AccountService
     *
     * @param accountRepository Reference to AccountRepository proxy
     */
    public AccountService(AccountRepository accountRepository, CustomerRepository customerRepository) {
        this.accountRepository = accountRepository;
        this.customerRepository = customerRepository;
    }

    /**
     * Return accounts by customer id
     *
     * @param customerId ID of customer
     * @return AccountServiceResult object contains result
     *
     */
    public AccountServiceResult getAccountsByCustomerId(
            String customerId) {

        // Check input data
        if (customerId == null || customerId.isBlank()) {
            return new AccountServiceResult(false,
                    "Customer ID must not be blank",
                    List.of());
        }

        // Call method to find accounts of customer by customer's ID
        try {
            List<Account> accounts = accountRepository.findAccountByCustomerId(customerId);
            if(accounts.isEmpty()){
                return new AccountServiceResult(false,
                        "No account found for this customer",
                        List.of());
            }
            return new AccountServiceResult(true,
                    "Get account successfully",
                    accounts);
        } catch (DataAccessException exc) {
            return new AccountServiceResult(false,
                    "Cannot retrieve data from database",
                    List.of());
        }

    }

    /**
     * Return account information by its number
     *
     * @param accountNumber Number of account
     * @return AccountServiceResult object contains result
     */
    public AccountServiceResult getAccountByAccountNumber(
            String accountNumber) {

        // Check input data
        if (accountNumber == null || accountNumber.isBlank()) {
            return new AccountServiceResult(false,
                    "Account number must not be blank",
                    List.of());
        }

        // Call method find account by its number
        try {

            Optional<Account> check = accountRepository.findById(accountNumber);
            if(check.isEmpty()){
                return new AccountServiceResult(false,
                        "This account doesn't exist",
                        List.of());
            }

            List<Account> accounts = new ArrayList<>();
            accounts.add(check.get());

            return new AccountServiceResult(true,
                    "Get account successfully",
                    accounts);

        } catch (DataAccessException exc) {
            return new AccountServiceResult(false,
                    "Cannot retrieve data from database",
                    List.of());
        }

    }

    /**
     * Create new account by number of account & customer ID
     *
     * @param accountNumber Number of account
     * @param customerId ID of customer
     * @return AccountServiceResult object contains result
     *
     */
    public AccountServiceResult createAccount(String accountNumber, String customerId) {

        // Check input data
        // ID must have 12 digit
        if (customerId == null || !customerId.matches("\\d{12}")) {
            return new AccountServiceResult(false,
                    "Customer ID must have 12 digits",
                    List.of());
        }

        // Account number must have 6 digit
        if (accountNumber == null || !accountNumber.matches("\\d{6}")) {
            return new AccountServiceResult(false,
                    "Account number must have 6 digits",
                    List.of());
        }

        // Check whether customer exists
        if (!customerRepository.existsById(customerId)) {
            return new AccountServiceResult(
                    false,
                    "Customer does not exist",
                    List.of()
            );
        }

        // Check whether account already exists
        AccountServiceResult check = getAccountByAccountNumber(accountNumber);
        if(check.isSuccess()){
            return new AccountServiceResult(false,
                    "Account number already exists",
                    List.of());
        }

        Account account = new Account();
        account.setAccountNumber(accountNumber);
        account.setCustomerId(customerId);
        account.setBalance(BigDecimal.ZERO);

        try{
            accountRepository.save(account);

            List<Account> accounts = new ArrayList<>();
            accounts.add(account);

            return new AccountServiceResult(true,
                    "Create new account successfully",
                    accounts);
        } catch (DataAccessException exc) {
            System.out.println(exc.getMessage());
            return new AccountServiceResult(false,
                    "Cannot retrieve data from database",
                    List.of());
        }

    }

}
