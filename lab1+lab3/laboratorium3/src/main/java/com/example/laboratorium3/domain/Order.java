package com.example.laboratorium3.domain;

import javax.persistence.*;
import java.util.UUID;

@Entity
@Table(name = "orders")
public class Order {
    @Id
    private UUID id;
    private String userId;
    public Order() {}
    public Order(String userId) {
        this.id = UUID.randomUUID();
        this.userId = userId;
    }
}