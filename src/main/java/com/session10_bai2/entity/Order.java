package com.session10_bai2.entity;



import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ManyToOne voi User
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private Double totalAmount;

    @Column(nullable = false)
    private String status;

    public Order() {}

    public Order(User user, Double totalAmount) {
        this.user = user;
        this.totalAmount = totalAmount;
        this.status = "PENDING";
    }

    public Long getId() { return id; }
    public User getUser() { return user; }
    public Double getTotalAmount() { return totalAmount; }
    public String getStatus() { return status; }
    public void setId(Long id) { this.id = id; }
    public void setUser(User user) { this.user = user; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }
    public void setStatus(String status) { this.status = status; }
}
