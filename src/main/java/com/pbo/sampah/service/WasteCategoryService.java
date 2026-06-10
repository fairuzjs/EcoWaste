package com.pbo.sampah.service;

import com.pbo.sampah.model.WasteCategory;
import java.util.List;

public interface WasteCategoryService {
    List<WasteCategory> getAllCategories();
    WasteCategory getCategoryById(Long id);
    WasteCategory createCategory(WasteCategory category);
    WasteCategory updateCategory(Long id, WasteCategory categoryDetails);
    void deleteCategory(Long id);
}
