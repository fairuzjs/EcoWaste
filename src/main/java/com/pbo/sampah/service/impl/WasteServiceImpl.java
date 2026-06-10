package com.pbo.sampah.service.impl;

import com.pbo.sampah.exception.ResourceNotFoundException;
import com.pbo.sampah.model.Waste;
import com.pbo.sampah.model.WasteCategory;
import com.pbo.sampah.repository.WasteRepository;
import com.pbo.sampah.service.WasteCategoryService;
import com.pbo.sampah.service.WasteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WasteServiceImpl implements WasteService {

    private final WasteRepository wasteRepository;
    private final WasteCategoryService categoryService;

    @Autowired
    public WasteServiceImpl(WasteRepository wasteRepository, WasteCategoryService categoryService) {
        this.wasteRepository = wasteRepository;
        this.categoryService = categoryService;
    }

    @Override
    public List<Waste> getAllWastes() {
        return wasteRepository.findAll();
    }

    @Override
    public Waste getWasteById(Long id) {
        return wasteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Waste not found with id: " + id));
    }

    @Override
    public Waste createWaste(Waste waste, Long categoryId) {
        WasteCategory category = categoryService.getCategoryById(categoryId);
        waste.setCategory(category);
        return wasteRepository.save(waste);
    }

    @Override
    public Waste updateWaste(Long id, Waste wasteDetails, Long categoryId) {
        Waste waste = getWasteById(id);
        WasteCategory category = categoryService.getCategoryById(categoryId);
        
        waste.setNamaSampah(wasteDetails.getNamaSampah());
        waste.setCategory(category);
        
        return wasteRepository.save(waste);
    }

    @Override
    public void deleteWaste(Long id) {
        Waste waste = getWasteById(id);
        wasteRepository.delete(waste);
    }
}
