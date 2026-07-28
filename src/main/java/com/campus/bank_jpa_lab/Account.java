package com.campus.bank_jpa_lab;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Entity
@Table(name = "accounts")
@EntityListeners(AuditingEntityListener.class)
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 12)
    private String accountNumber;

    @Enumerated(EnumType.STRING)
    private AccountType type;

    // ALWAYS BigDecimal for money — never double (rounding errors)!
    @Column(nullable = false)
    private BigDecimal balance;

    // Many accounts -> one customer. Creates a customer_id FOREIGN KEY column.
    // @ManyToOne default fetch = EAGER (the "combo meal", slide 3.10).
    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    // --- Auditing Fields Added Here ---
    @CreatedDate
    @Column(updatable = false)
    private LocalDateTime createdAt; // stamped at INSERT

    @LastModifiedDate
    private LocalDateTime updatedAt; // re-stamped at every UPDATE

    @CreatedBy
    @Column(updatable = false)
    private String createdBy; // who opened the account

    @LastModifiedBy
    private String lastModifiedBy; // who last touched it

    // --- Constructors ---
    public Account() {
    }

    public Account(String accountNumber, AccountType type, BigDecimal balance, Customer customer) {
        this.accountNumber = accountNumber;
        this.type = type;
        this.balance = balance;
        this.customer = customer;
    }

    // --- Getters and Setters ---
    public Long getId() {
        return id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public AccountType getType() {
        return type;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    // --- Auditing Getters Added Here ---
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public String getLastModifiedBy() {
        return lastModifiedBy;
    }
}
