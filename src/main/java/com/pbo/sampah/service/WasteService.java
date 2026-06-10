package com.pbo.sampah.service;

import com.pbo.sampah.model.Waste;
import java.util.List;

public interface WasteService {
    List<Waste> getAllWastes();
    Waste getWasteById(Long id);
    Waste createWaste(Waste waste, Long categoryId);
    Waste updateWaste(Long id, Waste wasteDetails, Long categoryId);
    void deleteWaste(Long id);
}
