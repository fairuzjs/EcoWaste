package com.pbo.sampah.service.impl;

import com.pbo.sampah.dto.TransactionRequest;
import com.pbo.sampah.exception.ResourceNotFoundException;
import com.pbo.sampah.model.User;
import com.pbo.sampah.model.Waste;
import com.pbo.sampah.model.WasteTransaction;
import com.pbo.sampah.model.TransactionStatus;
import com.pbo.sampah.repository.WasteTransactionRepository;
import com.pbo.sampah.service.UserService;
import com.pbo.sampah.service.WasteService;
import com.pbo.sampah.service.WasteTransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WasteTransactionServiceImpl implements WasteTransactionService {

    private final WasteTransactionRepository transactionRepository;
    private final UserService userService;
    private final WasteService wasteService;

    @Autowired
    public WasteTransactionServiceImpl(WasteTransactionRepository transactionRepository, 
                                       UserService userService, 
                                       WasteService wasteService) {
        this.transactionRepository = transactionRepository;
        this.userService = userService;
        this.wasteService = wasteService;
    }

    @Override
    public List<WasteTransaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    @Override
    public WasteTransaction getTransactionById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found with id: " + id));
    }

    @Override
    public WasteTransaction createTransaction(TransactionRequest request) {
        User user = userService.getUserById(request.getUserId());
        Waste waste = wasteService.getWasteById(request.getWasteId());
        TransactionStatus status = request.getStatus() != null ? request.getStatus() : TransactionStatus.APPROVED;

        WasteTransaction transaction = new WasteTransaction(user, waste, request.getJumlahKg(), request.getTanggal(), status);
        return transactionRepository.save(transaction);
    }

    @Override
    public WasteTransaction updateTransaction(Long id, TransactionRequest request) {
        WasteTransaction transaction = getTransactionById(id);
        User user = userService.getUserById(request.getUserId());
        Waste waste = wasteService.getWasteById(request.getWasteId());

        transaction.setUser(user);
        transaction.setWaste(waste);
        transaction.setJumlahKg(request.getJumlahKg());
        transaction.setTanggal(request.getTanggal());
        if (request.getStatus() != null) {
            transaction.setStatus(request.getStatus());
        }

        return transactionRepository.save(transaction);
    }

    @Override
    public WasteTransaction updateTransactionStatus(Long id, TransactionStatus status) {
        WasteTransaction transaction = getTransactionById(id);
        transaction.setStatus(status);
        return transactionRepository.save(transaction);
    }

    @Override
    public void deleteTransaction(Long id) {
        WasteTransaction transaction = getTransactionById(id);
        transactionRepository.delete(transaction);
    }
}
