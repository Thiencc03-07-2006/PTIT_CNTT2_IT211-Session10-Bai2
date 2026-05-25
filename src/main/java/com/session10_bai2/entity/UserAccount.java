package com.session10_bai2.entity;



import jakarta.persistence.*;

@Entity
@Table(name = "user_accounts")
public class UserAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // OneToOne voi User
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(nullable = false)
    private Double balance;

    public UserAccount() {}

    public UserAccount(User user, Double balance) {
        this.user = user;
        this.balance = balance;
    }

    public Long getId() { return id; }
    public User getUser() { return user; }
    public Double getBalance() { return balance; }
    public void setId(Long id) { this.id = id; }
    public void setUser(User user) { this.user = user; }
    public void setBalance(Double balance) { this.balance = balance; }
}
