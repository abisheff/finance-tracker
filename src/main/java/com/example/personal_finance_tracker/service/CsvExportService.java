package com.example.personal_finance_tracker.service;

import com.example.personal_finance_tracker.entity.Transaction;
import com.example.personal_finance_tracker.entity.User;
import com.example.personal_finance_tracker.exception.NotFoundException;
import com.example.personal_finance_tracker.repository.TransactionRepository;
import com.example.personal_finance_tracker.repository.UserRepository;
import com.opencsv.CSVWriter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.io.StringWriter;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CsvExportService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;

    public String exportToCsv(String username, LocalDate from, LocalDate to) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new NotFoundException("User not found"));

        List<Transaction> transactions = transactionRepository
                .findByUserIdAndDateRange(user.getId(), from, to);

        StringWriter sw = new StringWriter();
        try (CSVWriter writer = new CSVWriter(sw)) {
            writer.writeNext(new String[]{
                    "ID", "Date", "Type", "Category", "Amount", "Description"
            });
            for (Transaction t : transactions) {
                writer.writeNext(new String[]{
                        String.valueOf(t.getId()),
                        t.getTransactionDate().toString(),
                        t.getType().name(),
                        t.getCategory(),
                        t.getAmount().toPlainString(),
                        t.getDescription() != null ? t.getDescription() : ""
                });
            }
        } catch (Exception e) {
            throw new RuntimeException("Failed to generate CSV", e);
        }
        return sw.toString();
    }
}
