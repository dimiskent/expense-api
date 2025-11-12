package be.skenteridis.expenses.service;

import be.skenteridis.expenses.dto.*;
import be.skenteridis.expenses.model.Expense;
import be.skenteridis.expenses.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ExpenseService {
    private final ExpenseRepository repository;
    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    public List<ExpenseResponseDTO> getExpenses() {
        return repository.findAll().stream().map(e -> {
            ExpenseResponseDTO res = new ExpenseResponseDTO();
            res.setId(e.getId());
            res.setAmount(e.getAmount());
            res.setName(e.getName());
            res.setCategory(e.getCategory());
            res.setDate(e.getDate());
            return res;
        }).toList();
    }

    public ExpenseResponseDTO addExpense(ExpenseRequestDTO dto) {
        Expense expense = new Expense();
        expense.setName(dto.getName());
        expense.setCategory(dto.getCategory());
        expense.setAmount(dto.getAmount());
        expense.setDate(dto.getDate());

        Expense result = repository.save(expense);
        ExpenseResponseDTO response = new ExpenseResponseDTO();

        response.setId(result.getId());
        response.setName(result.getName());
        response.setCategory(result.getCategory());
        response.setAmount(result.getAmount());
        response.setDate(result.getDate());

        return response;
    }

    public List<ExpenseSummaryDTO> getSummary() {
        return repository.getSummaryByCategory().stream().map(o -> {
            ExpenseSummaryDTO dto = new ExpenseSummaryDTO();
            dto.setCategory((String) o[0]);
            dto.setAmount((Double) o[1]);
            return dto;
        }).toList();
    }

    public List<ExpenseResponseDTO> getExpensesByDateRange(LocalDate date1, LocalDate date2) {
        return repository.findByDateBetween(date1, date2).stream().map(e -> {
            ExpenseResponseDTO res = new ExpenseResponseDTO();
            res.setId(e.getId());
            res.setAmount(e.getAmount());
            res.setName(e.getName());
            res.setCategory(e.getCategory());
            res.setDate(e.getDate());
            return res;
        }).toList();
    }
}
