package com.pbo.sampah.repository;

import com.pbo.sampah.model.Waste;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WasteRepository extends JpaRepository<Waste, Long> {
    List<Waste> findByCategory_IdCategory(Long categoryId);
}
