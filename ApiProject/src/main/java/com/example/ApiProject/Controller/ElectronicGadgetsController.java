package com.example.ApiProject.Controller;


import com.example.ApiProject.EGEntity.*;
import com.example.ApiProject.Service.ElectronicGadgetsService;
import lombok.Getter;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/gadget")
public class ElectronicGadgetsController {
    @Autowired
    private ElectronicGadgetsService electronicGadgetsService;

    @PostMapping
    public ResponseEntity<?> saveGadget(@RequestBody List<ElectronicGadget> electronicGadget){
        OrderSummary electronicGadget1=electronicGadgetsService.saveGadget(electronicGadget);
        return ResponseEntity.ok(Map.of("gadget saved",electronicGadget1));
    }

    @GetMapping
    public ResponseEntity<List<ElectronicGadget>> fetchAllProducts(){
        List<ElectronicGadget> list=electronicGadgetsService.fetchAllProducts();
        return ResponseEntity.ok(list);
    }

    @GetMapping("/name")
    public ResponseEntity<ElectronicGadget> fetchByName(@RequestParam String itemName) {
        return ResponseEntity.of(electronicGadgetsService.fetchByName(itemName));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteGadget(@PathVariable Long id) {
        try {
            ElectronicGadget deleteById = electronicGadgetsService.deleteGadget(id);
            return ResponseEntity.ok(Map.of("message,message,deleted successfully", deleteById));
        }
        catch (RuntimeException ex){
            return ResponseEntity.status(404).body(Map.of("id",ex.getMessage()));
        }
    }

    @PutMapping("/{id}/update")
    public ResponseEntity<?> updateProduct(@PathVariable Long id,@RequestBody ElectronicGadget electronicGadget) {
        try {
            ElectronicGadget updatedGadget = electronicGadgetsService.updateProduct(id,electronicGadget);
            return ResponseEntity.ok(Map.of(
                    "message", "Gadget updated successfully",
                    "updatedGadget", updatedGadget
            ));
        } catch (RuntimeException ex) {
            return ResponseEntity.status(404).body(Map.of(
                    "message", ex.getMessage()
            ));
        }
    }

    @PatchMapping("/{id}/update")
    public ResponseEntity<?> updateSingleField(@PathVariable Long id, @RequestBody Map<String,Object> updates) {
        try {
            ElectronicGadget electronicGadget = electronicGadgetsService.updateSingleField(id, updates);
            return ResponseEntity.ok(Map.of("updated", electronicGadget));
        }
        catch (RuntimeException rx){
            return ResponseEntity.status(404).body(Map.of("NOT FOUND",rx.getMessage()));
        }
    }

}
