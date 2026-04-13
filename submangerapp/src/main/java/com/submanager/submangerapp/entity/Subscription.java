package com.submanager.submangerapp.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Subscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private double cost;
    private String billingCycle; // MONTHLY / YEARLY
    private LocalDate nextBillingDate;
    private String category;
}