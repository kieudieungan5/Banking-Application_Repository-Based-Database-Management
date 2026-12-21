package vn.bank.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import vn.bank.entities.Customer;

import java.util.Optional;

/**
 * This interface inherits method defined in JpaRepository,
 * Spring Data JPA provides implementations of these methods at runtime through SimpleJpaRepository
 */

public interface CustomerRepository
            extends JpaRepository<Customer, String> {

    /**
     * Spring Data JPA analyzes method name & find query's condition,
     * create object Query with this condition.
     * Entity Manager provides API to send Query.
     * Hibernate compiles Query into SQL, execute through JDBC.
     * JDBC connects to database & execute on database
     */

    /**
     * Find customer ID who owns this account
     *
     * @param accountNumber Number of account
     * @return Optional<Customer> ID of customer or null value
     */
    @Query("""
    SELECT c
        FROM Customer c
           WHERE c.id = (
               SELECT a.customerId
                   From Account a
                       WHERE a.accountNumber=:accountNumber
               )
               """
    )
    Optional<Customer> findByAccountNumber(String accountNumber);

}
