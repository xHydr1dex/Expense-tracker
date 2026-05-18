package com.example.expense.service;

import com.example.expense.entity.Expense;
import com.example.expense.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class ExpenseService {

    private final ExpenseRepository repo;

    public ExpenseService(ExpenseRepository repo) {
        this.repo = repo;
    }

    public List<Expense> getAll() {
        return repo.findAll();
    }

    public Optional<Expense> getById(Long id) {
        return repo.findById(id);
    }

    public Expense save(Expense expense) {
        return repo.save(expense);
    }

    public Expense update(Long id, Expense incoming) {
        Expense existing = repo.findById(id).orElse(null);
        if (existing == null) {
            return null;
        }
        existing.setTitle(incoming.getTitle());
        existing.setAmount(incoming.getAmount());
        existing.setCategory(incoming.getCategory());
        existing.setDate(incoming.getDate());
        existing.setNote(incoming.getNote());
        return repo.save(existing);
    }

    public boolean delete(Long id) {
        if (!repo.existsById(id)) {
            return false;
        }
        repo.deleteById(id);
        return true;
    }

    public List<Expense> getByCategory(String category) {
        return repo.findByCategory(category);
    }

    // returns total + per-category breakdown for the given month
    public Map<String, Object> getMonthlySummary(int year, int month) {
        YearMonth ym = YearMonth.of(year, month);
        LocalDate start = ym.atDay(1);
        LocalDate end = ym.atEndOfMonth();

        List<Expense> expenses = repo.findByDateBetween(start, end);

        BigDecimal total = BigDecimal.ZERO;
        Map<String, BigDecimal> byCategory = new HashMap<>();

        for (Expense e : expenses) {
            total = total.add(e.getAmount());
            byCategory.merge(e.getCategory(), e.getAmount(), BigDecimal::add);
        }

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("year", year);
        result.put("month", month);
        result.put("totalExpenses", expenses.size());
        result.put("totalAmount", total);
        result.put("byCategory", byCategory);
        return result;
    }
}
