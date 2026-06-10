package com.pbo.sampah.repository;

import com.pbo.sampah.model.WasteTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WasteTransactionRepository extends JpaRepository<WasteTransaction, Long> {
    
    List<WasteTransaction> findByUser_IdUser(Long userId);
    
    @Query("SELECT SUM(w.jumlahKg) FROM WasteTransaction w")
    Double sumTotalSampahKg();
    
    @Query("SELECT SUM(w.jumlahKg) FROM WasteTransaction w WHERE w.user.idUser = :userId")
    Double sumTotalSampahKgByUserId(Long userId);

    @Query("SELECT SUM(w.jumlahKg) FROM WasteTransaction w WHERE w.waste.category.idCategory = :categoryId")
    Double sumTotalSampahKgByCategoryId(Long categoryId);
}
