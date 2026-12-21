package vn.bank.controllers;

import org.springframework.web.bind.annotation.*;
import vn.bank.services.AccountService;
import vn.bank.datas.AccountServiceResult;

/**
 * This class handles HTTP requests about account.
 */

@CrossOrigin(origins = "http://localhost:63342") //Allow Origin "http://localhost:63342" from browser read response
@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    /**
     * Object provides account-related service.
     */

    private final AccountService accountService;

    /**
     * Construct an AccountController.
     *
     * @param accountService Object AccountService
     */
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    /**
     * Handle account search requests with HTTP method GET & URL parameter "action=searchByCustomerId".
     * Example: GET /api/accounts?action=searchByCustomerId&customerId=123456789123
     *
     * @param customerId ID of customer
     * @return AccountSearchResult Object contains result
     */

    @GetMapping(params = "action=searchByCustomerId")
    public AccountServiceResult searchAccounts(
            @RequestParam String customerId) {

            return accountService.getAccountsByCustomerId(customerId);

        }


    /**
     * Handle account search requests with HTTP method GET & URL parameter "action=searchByAccountNumber".
     * Example: GET /api/accounts?action=searchByAccountNumber&accountNumber=123456
     *
     * @param accountNumber Number of account
     * @return AccountSearchResult Object contains result
     */

    @GetMapping(params = "action=searchByAccountNumber")
    public AccountServiceResult getAccount(
            @RequestParam String accountNumber) {

            return accountService.getAccountByAccountNumber(accountNumber);

        }


    /**
     * Handle account create requests with HTTP method POST & URL parameter "action=create".
     * Example: POST /api/accounts?action=create&accountNumber=123456&customerId=123456789123
     *
     * @param accountNumber Number of account
     * @param customerId ID of customer
     * @return AccountSearchResult Object contains result
     */

    @PostMapping(params = "action=create")
    public AccountServiceResult createAccount(
            @RequestParam String accountNumber,
            @RequestParam String customerId) {

        return accountService.createAccount(accountNumber, customerId);

    }

}
