package com.pbo.sampah.controller;

import com.pbo.sampah.model.Waste;
import com.pbo.sampah.service.WasteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wastes")
public class WasteController {

    private final WasteService wasteService;

    @Autowired
    public WasteController(WasteService wasteService) {
        this.wasteService = wasteService;
    }

    @GetMapping
    public ResponseEntity<List<Waste>> getAllWastes() {
        return new ResponseEntity<>(wasteService.getAllWastes(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Waste> getWasteById(@PathVariable Long id) {
        return new ResponseEntity<>(wasteService.getWasteById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Waste> createWaste(@RequestBody Waste waste, @RequestParam Long categoryId) {
        return new ResponseEntity<>(wasteService.createWaste(waste, categoryId), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Waste> updateWaste(@PathVariable Long id, @RequestBody Waste waste, @RequestParam Long categoryId) {
        return new ResponseEntity<>(wasteService.updateWaste(id, waste, categoryId), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWaste(@PathVariable Long id) {
        wasteService.deleteWaste(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
