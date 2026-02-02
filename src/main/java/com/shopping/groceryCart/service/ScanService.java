package com.shopping.groceryCart.service;

import com.shopping.groceryCart.repository.FoodRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class ScanService {

    private final FoodRepository foodRepo;

    public ScanService(FoodRepository foodRepo) {
        this.foodRepo = foodRepo;
    }

    public Map<String, List<String>> scanFile(String fileName) {

        // ---- MOCK AI RESULT (later you can add OCR / Vision API) ----
        List<String> detectedItems = List.of(
                "Milk", "Bread", "Apple", "Rice"
        );

        List<String> available = new ArrayList<>();
        List<String> notAvailable = new ArrayList<>();

//        for (String item : detectedItems) {
//            if (foodRepo.findByNameIgnoreCase(item).isPresent()) {
//                available.add(item);
//            } else {
//                notAvailable.add(item);
//            }
//        }

        return Map.of(
                "available", available,
                "notAvailable", notAvailable
        );
    }
}
