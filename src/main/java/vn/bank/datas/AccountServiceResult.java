package vn.bank.datas;

import vn.bank.entities.Account;

import java.util.List;

public class AccountServiceResult {

    private final boolean success;

    private final String message;

    private final List<Account> accounts;

    public AccountServiceResult(boolean success, String message, List<Account> accounts) {
        this.success = success;
        this.message = message;
        this.accounts = accounts;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public List<Account> getAccounts() {
        return accounts;
    }
}
