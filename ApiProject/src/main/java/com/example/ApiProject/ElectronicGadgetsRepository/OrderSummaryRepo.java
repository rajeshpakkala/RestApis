package com.example.ApiProject.ElectronicGadgetsRepository;

import com.example.ApiProject.EGEntity.OrderSummary;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderSummaryRepo extends JpaRepository<OrderSummary,Long> {
}
