package vn.bank.controllers;

import org.springframework.web.bind.annotation.*;
import vn.bank.datas.TransactionRequest;
import vn.bank.services.TransactionService;
import vn.bank.datas.TransactionHistoryResult;
import vn.bank.datas.TransactionServiceResponse;

/**
 * This class handles HTTP requests about transactions.
 */

@CrossOrigin(origins = "http://localhost:63342") //Allow Origin "http://localhost:63342" from browser read response
@RestController
// Map all HTTP requests relating to transactions to this base path
@RequestMapping ("/api/transactions")
public class TransactionController {

    /**
     * Object provides transaction-related service.
     */
    private final TransactionService transactionService;

    /**
     * Construct an TransactionController.
     *
     * @param transactionService Object TransactionService
     */
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    /**
     * Handle transfer requests with HTTP method POST
     * Example: POST /api/transactions/transfer
     *
     * @param request The transfer request contains transaction details
     * @return ransactionServiceResponse Object contains transfer result
     */

    @PostMapping("/transfer")
    public TransactionServiceResponse transfer(
            @RequestBody TransactionRequest request) {

        return transactionService.transfer(
                request.getCustomerId(),
                request.getAccountSource(),
                request.getAccountDestination(),
                request.getAmount()
        );

    }

    /**
     * Handle withdrawal requests with HTTP method POST
     * Example: POST /api/transactions/withdrawal
     *
     * @param request The withdrawal request contains transaction details
     * @return TransactionResponse Object contains withdrawal result
     */

    @PostMapping("/withdrawal")
    public TransactionServiceResponse withdraw(
            @RequestBody TransactionRequest request) {

        return transactionService.withdraw(
                request.getCustomerId(),
                request.getAccountSource(),
                request.getAmount()
        );

    }

    /**
     * Handle deposit requests with HTTP method POST
     * Example: POST /api/transactions/deposit
     *
     * @param request The deposit request contains transaction details
     * @return TransactionResponse Object contains deposit result
     */

    @PostMapping("/deposit")
    public TransactionServiceResponse deposit(
            @RequestBody TransactionRequest request) {

        return transactionService.deposit(
                request.getCustomerId(),
                request.getAccountSource(),
                request.getAmount()
        );

    }

    /**
     * Handle transaction search requests with HTTP method GET & URL parameter "action=getTransactionByCustomerId".
     * Example: GET /api/transactions?action=getTransactionByCustomerId&customerId=123456789123
     *
     * @param customerId ID of customer
     * @return TransactionHistoryResult Object contains result
     */

    @GetMapping(params ="action=getTransactionByCustomerId")
    public TransactionHistoryResult getTransactionHistoryByCustomerId(
            @RequestParam String customerId) {

            return transactionService.getTransactionByCustomerId(
                    customerId
            );

    }

    /**
     * Handle transaction search requests with HTTP method GET & URL parameter "action=getTransactionByAccountNumber".
     * Example: GET /api/transactions?action=getTransactionByAccountNumber&accountNumber=123456
     *
     * @param accountNumber Number of account
     * @return TransactionHistoryResult Object contains result
     */

    @GetMapping(params ="action=getTransactionByAccountNumber")
    public TransactionHistoryResult getTransactionHistoryByAccountNumber(
            @RequestParam String accountNumber) {

        return transactionService.getTransactionByAccount(
                    accountNumber);

    }

}
