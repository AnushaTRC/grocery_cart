package com.shopping.groceryCart.controller;

import com.shopping.groceryCart.service.ScanService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class ScanController {

    private final ScanService scanService;

    public ScanController(ScanService scanService) {
        this.scanService = scanService;
    }

    @PostMapping("/scan")
    public Map<String, Object> scanFile(
            @RequestParam("file") MultipartFile file) {

        Map<String, List<String>> result =
                scanService.scanFile(file.getOriginalFilename());

        return Map.of(
                "message", "Scan completed",
                "result", result
        );
    }
}
