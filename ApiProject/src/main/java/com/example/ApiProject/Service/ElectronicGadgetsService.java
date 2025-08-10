package com.example.ApiProject.Service;

import com.example.ApiProject.EGEntity.*;
import com.example.ApiProject.ElectronicGadgetsRepository.*;
import com.fasterxml.jackson.core.PrettyPrinter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ElectronicGadgetsService {
    @Autowired
    private ElectronicGadgetsRepo electronicGadgetsRepo;
    @Autowired
    private OrderSummaryRepo orderSummaryRepo;

    public OrderSummary saveGadget(List<ElectronicGadget> electronicGadget) {
        double totalAmount = 0.0;
        OrderSummary os=new OrderSummary();
orderSummaryRepo.save(os);
        for(ElectronicGadget eg : electronicGadget){
            double amount = eg.getQuantity() * eg.getPrice();
            eg.setAmount(amount);
            totalAmount+=amount;
            eg.setOrderSummary(os);
        }

        electronicGadgetsRepo.saveAll(electronicGadget);

        os.setElectronicGadget(electronicGadget);
        os.setTotal_amount(totalAmount);
    return orderSummaryRepo.save(os);
    }

    public List<ElectronicGadget> fetchAllProducts() {
        return electronicGadgetsRepo.findAll();
    }

    public Optional<ElectronicGadget> fetchByName(String itemName) {
        return electronicGadgetsRepo.findByName(itemName);

    }

    public ElectronicGadget deleteGadget(Long id) {
        ElectronicGadget e= electronicGadgetsRepo.findById(id).orElseThrow(()-> new RuntimeException("id not found"));
        electronicGadgetsRepo.deleteById(id);
        return e;
    }


    public ElectronicGadget updateProduct(Long id, ElectronicGadget electronicGadget) {
        return electronicGadgetsRepo.findById(id)
                .map(existingObj -> {
                    // Update gadget fields
                    existingObj.setItemName(electronicGadget.getItemName());
                    existingObj.setQuantity(electronicGadget.getQuantity());
                    existingObj.setPrice(electronicGadget.getPrice());

                    double amount = electronicGadget.getQuantity() * electronicGadget.getPrice();
                    existingObj.setAmount(amount);
                    OrderSummary orderSummary = existingObj.getOrderSummary();
                    if (orderSummary == null) {
                        orderSummary = new OrderSummary();
                    }
                    orderSummary.setTotal_amount(amount);
                    existingObj.setOrderSummary(orderSummary);

                    return electronicGadgetsRepo.save(existingObj);
                })
                .orElseThrow(() -> new RuntimeException("Gadget not found with id " + id));
    }


    public ElectronicGadget updateSingleField(Long id, Map<String, Object> updates) {
        ElectronicGadget gadget = electronicGadgetsRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("NOT FOUND ID"));

        if (updates.containsKey("serNum")) {
            gadget.setSerNum(((Number) updates.get("serNum")).longValue());
        }
        if (updates.containsKey("itemName")) { // match your entity field name
            gadget.setItemName((String) updates.get("itemName"));
        }
        if (updates.containsKey("price")) {
            gadget.setPrice(((Number) updates.get("price")).doubleValue());
        }
        if (updates.containsKey("quantity")) {
            gadget.setQuantity(((Number) updates.get("quantity")).intValue());
        }

        // Update amount if price or quantity changed
        if (updates.containsKey("price") || updates.containsKey("quantity")) {
            gadget.setAmount(gadget.getPrice() * gadget.getQuantity());
        }

        return electronicGadgetsRepo.save(gadget);
    }

}
