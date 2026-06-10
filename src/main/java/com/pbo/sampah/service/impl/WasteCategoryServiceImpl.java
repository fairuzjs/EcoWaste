package com.pbo.sampah.service.impl;

import com.pbo.sampah.exception.ResourceNotFoundException;
import com.pbo.sampah.model.WasteCategory;
import com.pbo.sampah.repository.WasteCategoryRepository;
import com.pbo.sampah.service.WasteCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WasteCategoryServiceImpl implements WasteCategoryService {

    private final WasteCategoryRepository categoryRepository;

    @Autowired
    public WasteCategoryServiceImpl(WasteCategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public List<WasteCategory> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public WasteCategory getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
    }

    @Override
    public WasteCategory createCategory(WasteCategory category) {
        return categoryRepository.save(category);
    }

    @Override
    public WasteCategory updateCategory(Long id, WasteCategory categoryDetails) {
        WasteCategory category = getCategoryById(id);
        category.setNamaKategori(categoryDetails.getNamaKategori());
        return categoryRepository.save(category);
    }

    @Override
    public void deleteCategory(Long id) {
        WasteCategory category = getCategoryById(id);
        categoryRepository.delete(category);
    }
}
