package com.example.oneToOneMapping.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int customerId;
    private String customerName;
    private String customerEmail;

    @OneToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinColumn(name = "profile_id",unique = true)
    private Profile profile;

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name="customer_id")//create FK in order table
    private List<Orders>orders;


    public Customer(Profile profile, String customerEmail, String customerName) {
        this.profile = profile;
        this.customerEmail = customerEmail;
        this.customerName = customerName;
    }

    public Customer(String customerName, String customerEmail, List<Orders> orders) {
        this.customerName = customerName;
        this.customerEmail = customerEmail;
        this.orders = orders;
    }
}
