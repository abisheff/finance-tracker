package com.example.personal_finance_tracker.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.personal_finance_tracker.dto.response.ReportResponse;
import com.example.personal_finance_tracker.entity.Transaction;
import com.example.personal_finance_tracker.entity.TransactionType;
import com.example.personal_finance_tracker.entity.User;
import com.example.personal_finance_tracker.exception.NotFoundException;
import com.example.personal_finance_tracker.repository.TransactionRepository;
import com.example.personal_finance_tracker.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ReportService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    public ReportResponse getReport(String username, LocalDate from, LocalDate to) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found"));

        List<Transaction> transactions = transactionRepository
                .findByUserIdAndDateRange(user.getId(), from, to);

        BigDecimal totalIncome = transactions.stream()
                .filter(t -> t.getType() == TransactionType.INCOME)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalExpense = transactions.stream()
                .filter(t -> t.getType() == TransactionType.EXPENSE)
                .map(Transaction::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return ReportResponse.builder()
                .from(from)
                .to(to)
                .totalIncome(totalIncome)
                .totalExpense(totalExpense)
                .netBalance(totalIncome.subtract(totalExpense))
                .build();
    }
}
