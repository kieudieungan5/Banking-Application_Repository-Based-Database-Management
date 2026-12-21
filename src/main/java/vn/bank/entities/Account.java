package vn.bank.entities;

import java.math.BigDecimal;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/*
 * This class represents an entity: Account
 * Use annotation @Entity to indicate that this is a JPA entity
 * Use annotation @Table to map this entity to table named ACC
 * Use annotation @Id to identify the primary key of this entity
 * Use annotation @Column to map this entity attribute to a corresponding database column
 */

@Entity
@Table(name = "ACC")

public class Account {

    @Column(name="cus_id")
    private String customerId;

    @Id
    @Column(name="number_account")
    private String accountNumber;

    private BigDecimal balance;

    public Account() {
    }

    public Account(String customerId, String number_account, BigDecimal balance) {
        this.customerId = customerId;
        this.accountNumber = number_account;
        this.balance = balance;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return customerId + " | "
                + accountNumber + " | "
                + balance + "đ";
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) return true;

        if (!(obj instanceof Account other)) return false;

        return Objects.equals(customerId, other.customerId)
                && Objects.equals(accountNumber, other.accountNumber)
                && Objects.equals(balance, other.balance);
    }

}
