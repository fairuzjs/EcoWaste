package com.pbo.sampah.service;

import com.pbo.sampah.dto.TransactionRequest;
import com.pbo.sampah.model.TransactionStatus;
import com.pbo.sampah.model.WasteTransaction;
import java.util.List;

public interface WasteTransactionService {
    List<WasteTransaction> getAllTransactions();
    WasteTransaction getTransactionById(Long id);
    WasteTransaction createTransaction(TransactionRequest request);
    WasteTransaction updateTransaction(Long id, TransactionRequest request);
    WasteTransaction updateTransactionStatus(Long id, TransactionStatus status);
    void deleteTransaction(Long id);
}
