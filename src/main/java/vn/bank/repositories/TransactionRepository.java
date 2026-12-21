package vn.bank.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import vn.bank.entities.Transaction;

import java.util.List;

/**
 * This interface inherits method defined in JpaRepository,
 * Spring Data JPA provides implementations of these methods at runtime through SimpleJpaRepository
 */

public interface TransactionRepository
        extends JpaRepository<Transaction, String> {

    /**
     * Spring Data JPA analyzes method name & find query's condition,
     * create object Query with this condition.
     * Entity Manager provides API to send Query.
     * Hibernate compiles Query into SQL, execute through JDBC.
     * JDBC connects to database & execute on database
     */

    @Query("""
    SELECT t
    FROM Transaction t
    WHERE t.acc_receive=:accountNumber
    OR t.acc_source=:accountNumber
    ORDER BY t.time DESC
    """)
    /**
     * Find transactions of this account
     *
     * @param accountNumber Number of account
     * @return List<Transaction> List of transactions
     */
    List<Transaction> getTransactionByAccount(String accountNumber);



    @Query("""
    SELECT t
    FROM Transaction t
    WHERE t.acc_receive IN (
        SELECT a.accountNumber
        FROM Account a
        WHERE a.customerId=:customerId
    )
    OR t.acc_source IN (
        SELECT a.accountNumber
        FROM Account a
        WHERE a.customerId=:customerId
    )
    ORDER BY t.time DESC
    """)
    /**
     * Find transactions of this customer
     *
     * @param customerId ID of customer
     * @return List<Transaction> List of transactions
     */
    List<Transaction> getTransactionByCustomerId(String customerId);



}
