package vn.bank.datas;

import vn.bank.entities.Customer;

public class CustomerServiceResult {

    private final boolean success;

    private final String message;

    private final Customer customer;

    public CustomerServiceResult(boolean success, String message, Customer customer) {
        this.success = success;
        this.message = message;
        this.customer = customer;
    }

    public boolean isSuccess() {
        return success;
    }

    public String getMessage() {
        return message;
    }

    public Customer getCustomer() {
        return customer;
    }
}
