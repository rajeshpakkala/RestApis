package com.example.ApiProject.EGEntity;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="ElectronicGadget")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class ElectronicGadget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "SerialNumber")
    Long serNum;

    @Column(name="itemName")
    String itemName;

    @Column(name = "quantity")
    Integer quantity;

    @Column(name = "price")
    double price;

    @Column(name = "amount")
    double amount;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name="order-id")
    private OrderSummary orderSummary;


}
