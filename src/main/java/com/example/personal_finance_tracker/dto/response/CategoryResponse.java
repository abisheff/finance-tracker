package com.example.personal_finance_tracker.dto.response;

import com.example.personal_finance_tracker.entity.TransactionType;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CategoryResponse {
    private Long id;
    private String name;
    private TransactionType type;
    private String color;
    private Boolean isSystem;
}
