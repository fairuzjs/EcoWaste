package com.pbo.sampah.controller;

import com.pbo.sampah.dto.TransactionRequest;
import com.pbo.sampah.model.WasteTransaction;
import com.pbo.sampah.service.WasteTransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class WasteTransactionController {

    private final WasteTransactionService transactionService;

    @Autowired
    public WasteTransactionController(WasteTransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping
    public ResponseEntity<List<WasteTransaction>> getAllTransactions() {
        return new ResponseEntity<>(transactionService.getAllTransactions(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<WasteTransaction> getTransactionById(@PathVariable Long id) {
        return new ResponseEntity<>(transactionService.getTransactionById(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<WasteTransaction> createTransaction(@Valid @RequestBody TransactionRequest request) {
        return new ResponseEntity<>(transactionService.createTransaction(request), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<WasteTransaction> updateTransaction(@PathVariable Long id, @Valid @RequestBody TransactionRequest request) {
        return new ResponseEntity<>(transactionService.updateTransaction(id, request), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long id) {
        transactionService.deleteTransaction(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
