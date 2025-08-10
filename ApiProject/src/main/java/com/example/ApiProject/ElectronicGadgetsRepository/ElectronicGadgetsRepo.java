package com.example.ApiProject.ElectronicGadgetsRepository;

import com.example.ApiProject.EGEntity.ElectronicGadget;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface ElectronicGadgetsRepo extends JpaRepository<ElectronicGadget,Long> {
    @Query("SELECT e FROM ElectronicGadget e WHERE e.itemName = :itemName")
    Optional<ElectronicGadget> findByName(@Param("itemName") String itemName);
}
