package com.example.personal_finance_tracker.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import com.example.personal_finance_tracker.dto.request.TransactionRequest;
import com.example.personal_finance_tracker.dto.response.TransactionResponse;
import com.example.personal_finance_tracker.service.TransactionService;
import com.example.personal_finance_tracker.dto.request.TransactionRequest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @GetMapping("/me")
    public List<TransactionResponse> getAll(@AuthenticationPrincipal UserDetails userDetails) {
        return transactionService.getAll(userDetails.getUsername());
    }

    @PostMapping("/me")
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponse create(
            @AuthenticationPrincipal UserDetails userDetails,
            @Valid @RequestBody TransactionRequest request
    ) {
        return transactionService.create(userDetails.getUsername(), request);
    }

    @DeleteMapping("/me/{transactionId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long transactionId
    ) {
        transactionService.delete(userDetails.getUsername(), transactionId);
    }

    @PutMapping("/me/{transactionId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public TransactionResponse put(
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable Long transactionId,
            @Valid @RequestBody TransactionRequest request
    ){
        return transactionService.put(userDetails.getUsername(), transactionId, request)
    }
}
