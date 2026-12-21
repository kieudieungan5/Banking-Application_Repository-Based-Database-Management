package vn.bank.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.bank.entities.Account;

import java.util.List;

/**
 * This interface inherits method defined in JpaRepository,
 * Spring Data JPA provides implementations of these methods at runtime through SimpleJpaRepository
 */

public interface AccountRepository
        extends JpaRepository<Account, String> {

    /**
     * Spring Data JPA analyzes method name & find query's condition,
     * create object Query with this condition.
     * Entity Manager provides API to send Query.
     * Hibernate compiles Query into SQL, execute through JDBC.
     * JDBC connects to database & execute on database
     */

    /**
     * Find account entities by customer ID
     *
     * @param customerId ID of customer
     * @return List accounts of customer
     */
    List<Account> findAccountByCustomerId(String customerId);

    /**
     * Find if this account is owned by customer ID
     *
     * @param acc_source Number of source account
     * @param cus_id ID of customer
     * @return true if this account owned by this customer, in reverse false
     */
    boolean existsByAccountNumberAndCustomerId(String acc_source,
                                             String cus_id);

}
