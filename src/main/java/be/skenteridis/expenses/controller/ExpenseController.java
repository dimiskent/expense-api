package be.skenteridis.expenses.controller;

import be.skenteridis.expenses.dto.ExpenseRequestDTO;
import be.skenteridis.expenses.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@RequestMapping("/expenses")
public class ExpenseController {
    private final ExpenseService service;
    public ExpenseController(ExpenseService expenseService) {
        service = expenseService;
    }

    @GetMapping
    public ResponseEntity<?> getExpenses(@RequestParam(required = false) String start, @RequestParam(required = false) String end) {
        if(start != null && end != null && !start.isEmpty() && !end.isEmpty())
            return ResponseEntity.ok(service.getExpensesByDateRange(LocalDate.parse(start), LocalDate.parse(end)));
        else return ResponseEntity.ok(service.getExpenses());
    }

    @PostMapping
    public ResponseEntity<?> addExpense(@Valid @RequestBody ExpenseRequestDTO expense) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addExpense(expense));
    }

    @GetMapping("/summary")
    public ResponseEntity<?> getSummary() {
        return ResponseEntity.ok(service.getSummary());
    }
}