package com.example.personal_finance_tracker.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.example.personal_finance_tracker.entity.TransactionType;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TransactionResponse {
    private Long id;
    private TransactionType type;
    private BigDecimal amount;
    private String description;
    private LocalDate transactionDate;
    private String category;
}
