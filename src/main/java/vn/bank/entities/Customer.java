package vn.bank.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/*
 * This class represents an entity: Customer
 * Use annotation @Entity to indicate that this is a JPA entity
 * Use annotation @Table to map this entity to table named CUS
 * Use annotation @Id to identify the primary key of this entity
 */

@Entity
@Table(name="CUS")

public class Customer{

    private String name;

    @Id
    private String id;

    public String getName() {
        return name;
    }

    public String getCustomerId() {
        return id;
    }


    public Customer() {
    }

    public Customer(String customerId) {
        this.id = customerId;
        this.name = null;
    }

    public Customer(String customerId, String name) {
        this.name = name;
        this.id = customerId;
    }

}
