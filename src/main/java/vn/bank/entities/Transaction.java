package vn.bank.entities;

import jakarta.persistence.*;
import vn.bank.commons.TransactionStatus;
import vn.bank.commons.TransactionType;
import vn.bank.commons.Utils;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/*
 * This class represents an entity: Transaction
 * Use annotation @Entity to indicate that this is a JPA entity
 * Use annotation @Table to map this entity to table named TRANS
 * Use annotation @Id to identify the primary key of this entity
 */

@Entity
@Table(name="TRANS")

public class Transaction {

    @Id
    private String id_trans;

    @Enumerated(EnumType.STRING)
    private TransactionType type_trans;

    private String acc_source;

    private String acc_receive;

    private BigDecimal amount;

    private LocalDateTime time;

    @Enumerated(EnumType.STRING)
    private TransactionStatus status;

    public Transaction() {
    }

    public Transaction(TransactionType type,
                       String acc_source,
                       String acc_receive,
                       BigDecimal amount,
                       TransactionStatus status) {
        this.time = LocalDateTime.now();
        this.id_trans = Utils.generateTransactionId();
        this.type_trans = type;
        this.acc_source = acc_source;
        this.acc_receive = acc_receive;
        this.amount = amount;
        this.status = status;
    }

    public String getId_trans() {
        return id_trans;
    }

    public void setId_trans(String id_trans) {
        this.id_trans = id_trans;
    }

    public TransactionType getType_trans() {
        return type_trans;
    }

    public void setType_trans(TransactionType type_trans) {
        this.type_trans = type_trans;
    }

    public String getAcc_source() {
        return acc_source;
    }

    public void setAcc_source(String acc_source) {
        this.acc_source = acc_source;
    }

    public String getAcc_receive() {
        return acc_receive;
    }

    public void setAcc_receive(String acc_receive) {
        this.acc_receive = acc_receive;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
    }
}
