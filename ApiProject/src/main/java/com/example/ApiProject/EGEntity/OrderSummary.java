package com.example.ApiProject.EGEntity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@Table(name="OrderSummary")
public class OrderSummary {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "total_amount")
    private double total_amount;

    @JsonIgnore
    @OneToMany(mappedBy = "orderSummary", cascade = CascadeType.ALL)
    private List<ElectronicGadget> electronicGadget;

}
