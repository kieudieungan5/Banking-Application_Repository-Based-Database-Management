package vn.bank.services;

import jakarta.transaction.Transactional;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import vn.bank.commons.TransactionStatus;
import vn.bank.commons.TransactionType;
import vn.bank.datas.TransactionHistoryResult;
import vn.bank.datas.TransactionServiceResponse;
import vn.bank.entities.Account;
import vn.bank.entities.Transaction;
import vn.bank.repositories.AccountRepository;
import vn.bank.repositories.CustomerRepository;
import vn.bank.repositories.TransactionRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * This class offers business services fors transactions.
 * It holds a reference to TransactionRepository,
 * which provides methods for interacting with the database.
 * Use annotation @Service to mark this class as a Spring Bean, managed by Spring Container
 */

@Service
public class TransactionService {

    /**
     * Reference to TransactionRepository proxy
     */
    private final TransactionRepository transactionRepository;

    private final CustomerRepository customerRepository;

    private final AccountRepository accountRepository;

    /**
     * Create a TransactionService
     *
     * @param transactionRepository Reference to TransactionRepository proxy
     */
    public TransactionService(TransactionRepository transactionRepository,
                              CustomerRepository customerRepository,
                              AccountRepository accountRepository){
        this.transactionRepository = transactionRepository;
        this.customerRepository = customerRepository;
        this.accountRepository = accountRepository;
    }

    /**
     * Return list transactions of an account
     *
     * @param accountNumber Number of account
     * @return TransactionHistoryResult object contains result
     */
    public TransactionHistoryResult getTransactionByAccount(
            String accountNumber) {

        try {
            // Check input data
            if (accountNumber == null || accountNumber.isBlank()) {
                return new TransactionHistoryResult(false,
                        "Account number must not be blank",
                        List.of());
            }

            // Call method to find transactions of account
            List<Transaction> transactions = transactionRepository.
                    getTransactionByAccount(accountNumber);

            if (transactions.isEmpty()) {
                return new TransactionHistoryResult(false,
                        "This account has no transaction or doesn't exist",
                        List.of());
            }

            return new TransactionHistoryResult(true,
                    "Get transaction successfully.",
                    transactions);

        } catch (DataAccessException exc) {
            return new TransactionHistoryResult(false,
                    "Cannot retrieve data from database",
                    null);
        }

    }

    /**
     * Return list transactions of a customer
     *
     * @param customerId ID of customer
     * @return TransactionHistoryResult object contains result
     */

    public TransactionHistoryResult getTransactionByCustomerId(
            String customerId) {

        try {

            // Check input data
            if (customerId == null || customerId.isBlank()) {
                return new TransactionHistoryResult(false,
                        "Customer ID must not be blank",
                        List.of());
            }

            // Call method to find transactions of a customer
            List<Transaction> transactions = transactionRepository.
                    getTransactionByCustomerId(customerId);

            if (transactions.isEmpty()) {
                return new TransactionHistoryResult(false,
                        "This customer has no transaction or doesn't exist",
                        List.of());
            }

//            System.out.println("Transactions size: " + transactions.size());
//            System.out.println("Transactions: " + transactions);

            return new TransactionHistoryResult(true,
                    "Get transaction successfully.",
                    transactions);

        } catch (DataAccessException exc) {
            System.out.println(exc.getMessage());
            return new TransactionHistoryResult(false,
                    "Cannot retrieve data from database",
                    null);
        }

    }

    /**
     * Transfer form an account to another account, add transaction
     * Roll back balances and add FAILED transactions if transfer can not be executed
     *
     * @param customerId cus_id
     * @param accountSource acc_source
     * @param accountDestination acc_receive
     * @return
     */

    @Transactional()
    public TransactionServiceResponse transfer(String customerId,
                                               String accountSource,
                                               String accountDestination,
                                               BigDecimal amount) {

        try {

            // Check input data && business exceptions
            // Check whether customer exists
            if (!customerRepository.existsById(customerId)) {
                return new TransactionServiceResponse(TransactionStatus.FAILED,
                        "Customer does not exist",
                        null);
            }

            // Check whether source account exists
            Optional<Account> source = accountRepository.findById(accountSource);
            if (source.isEmpty()) {
                return new TransactionServiceResponse(TransactionStatus.FAILED,
                        "Source account is not found",
                        null);
            }
            Account sourceAccountFound = source.get();

            // Check whether destination account exists
            Optional<Account> destination = accountRepository.findById(accountDestination);
            if (destination.isEmpty()) {
                return new TransactionServiceResponse(TransactionStatus.FAILED,
                        "Destination account is not found",
                        null);
            }

            Account destinationAccountFound = destination.get();

            // Check whether customer who transfer owning source account
            if (!accountRepository.existsByAccountNumberAndCustomerId(accountSource,
                    customerId)) {
                return new TransactionServiceResponse(TransactionStatus.FAILED,
                        "Customer does not own this source account",
                        null);
            }

            // Check whether source account & destination account are different
            if (accountSource.equals(accountDestination)) {
                return new TransactionServiceResponse(TransactionStatus.FAILED,
                        "Can not transfer on the same account",
                        null);
            }

            // Check whether customer transfers valid amount
            if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                return new TransactionServiceResponse(TransactionStatus.FAILED,
                        "Amount must be greater than 0",
                        null);
            }

            // Update balance for source account
            if (sourceAccountFound.getBalance().compareTo(amount) < 0) {
                return new TransactionServiceResponse(TransactionStatus.FAILED,
                        "Insufficient balance",
                        null);
            }

            //Subtract balance of source account
            sourceAccountFound.setBalance(
                    sourceAccountFound.getBalance().
                            subtract(amount)
            );
            accountRepository.save(sourceAccountFound);

            //Add balance of destination account
            destinationAccountFound.setBalance(
                    destinationAccountFound.getBalance().
                            add(amount)
            );
            accountRepository.save(destinationAccountFound);

            // Add transaction & add an entity to the Persistence context
            Transaction transaction = new Transaction(TransactionType.TRANSFER,
                    accountSource,
                    accountDestination,
                    amount,
                    TransactionStatus.SUCCESS);
            transactionRepository.save(transaction);

            return new TransactionServiceResponse(TransactionStatus.SUCCESS,
                    "Transfer successfully.",
                    transaction.getId_trans());

        } catch (DataAccessException exc) {
            return new TransactionServiceResponse(TransactionStatus.FAILED,
                    "Cannot retrieve data from database",
                    null);
        }

    }

    /**
     * Withdraw from an account, add transaction
     * Roll back balances and add FAILED transactions if withdrawal can not be executed
     * Handle roll back error, insert transaction error, commit error
     *
     * @param customerId cus_id
     * @param accountSource acc_source
     * @return TransactionServiceResponse object contains result
     */

    @Transactional
    public TransactionServiceResponse withdraw(
            String customerId,
            String accountSource,
            BigDecimal amount) {

        try {


            // Check input data && business exceptions
            // Check whether customer exists
            if (!customerRepository.existsById(customerId)) {
                return new TransactionServiceResponse(TransactionStatus.FAILED,
                        "Customer does not exist",
                        null);
            }

            // Check whether account exists
            Optional<Account> check = accountRepository.findById(accountSource);
            if (check.isEmpty()) {
                return new TransactionServiceResponse(TransactionStatus.FAILED,
                        "Source account is not found",
                        null);
            }
            Account accountSourceFound = check.get();

            // Check whether customer who withdraws owning account
            if (!accountRepository.existsByAccountNumberAndCustomerId(accountSource,
                    customerId)) {
                return new TransactionServiceResponse(TransactionStatus.FAILED,
                        "Customer does not own this account",
                        null);
            }

            // Check whether customer withdraws valid amount
            if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                return new TransactionServiceResponse(TransactionStatus.FAILED,
                        "Amount must be greater than 0",
                        null);
            }

            if (accountSourceFound.getBalance().compareTo(amount) < 0) {
                return new TransactionServiceResponse(TransactionStatus.FAILED,
                        "Insufficient balance",
                        null);
            }

            //Subtract balance
            accountSourceFound.setBalance(
                    accountSourceFound.getBalance().
                            subtract(amount)
            );
            accountRepository.save(accountSourceFound);

            // Add transaction & add an entity to the Persistence context
            Transaction transaction = new Transaction(TransactionType.WITHDRAW,
                    accountSource,
                    null,
                    amount,
                    TransactionStatus.SUCCESS);

            transactionRepository.save(transaction);

            return new TransactionServiceResponse(TransactionStatus.SUCCESS,
                    "Withdraw successfully.",
                    transaction.getId_trans());

        } catch (DataAccessException exc) {
            return new TransactionServiceResponse(TransactionStatus.FAILED,
                    "Cannot retrieve data from database",
                    null);
        }

    }

    /**
     * Deposit to account, add transaction
     * Roll back balances and add FAILED transactions if deposit can not be executed
     *
     * @param customerId cus_id
     * @param accountSource acc_source
     * @return TransactionServiceResponse object contains result
     */

    @Transactional
    public TransactionServiceResponse deposit(
            String customerId,
            String accountSource,
            BigDecimal amount) {

        try {
            // Check input data
            // Check whether customer exists
            if (customerId == null || customerId.isBlank()) {
                return new TransactionServiceResponse(
                        TransactionStatus.FAILED,
                        "Customer ID is required",
                        null);
            }

            if (!customerRepository.existsById(customerId)) {
                return new TransactionServiceResponse(TransactionStatus.FAILED,
                        "Customer does not exist",
                        null);
            }

            // Check whether account exists
            if (accountSource == null || accountSource.isBlank()) {
                return new TransactionServiceResponse(
                        TransactionStatus.FAILED,
                        "Account number is required",
                        null);
            }

            Optional<Account> check = accountRepository.findById(accountSource);
            if (check.isEmpty()) {
                return new TransactionServiceResponse(TransactionStatus.FAILED,
                        "Source account is not found",
                        null);
            }
            Account accountSourceFound = check.get();

            // Check whether customer who deposits owning account
            if (!accountRepository.existsByAccountNumberAndCustomerId(accountSource,
                    customerId)) {
                return new TransactionServiceResponse(TransactionStatus.FAILED,
                        "Customer does not own this account",
                        null);
            }

            // Check whether customer deposits valid amount
            if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
                return new TransactionServiceResponse(TransactionStatus.FAILED,
                        "Amount must be greater than 0",
                        null);
            }

            //Subtract balance
            accountSourceFound.setBalance(
                    accountSourceFound.getBalance().
                            add(amount)
            );

            accountRepository.save(accountSourceFound);

            // Add transaction & add an entity to the Persistence context
            Transaction transaction = new Transaction(TransactionType.DEPOSIT,
                    accountSource,
                    null,
                    amount,
                    TransactionStatus.SUCCESS);
            transactionRepository.save(transaction);

            return new TransactionServiceResponse(TransactionStatus.SUCCESS,
                    "Deposit successfully.",
                    transaction.getId_trans());

        } catch (DataAccessException exc) {
            return new TransactionServiceResponse(TransactionStatus.FAILED,
                    "Cannot retrieve data from database",
                    null);
        }

    }

}
