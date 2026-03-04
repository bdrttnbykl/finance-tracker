package com.bedrettin.finane_tracker.controller;

import com.bedrettin.finane_tracker.dto.BudgetSummaryResponse;
import com.bedrettin.finane_tracker.dto.MonthlySummaryResponse;
import com.bedrettin.finane_tracker.repository.TransactionRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.time.LocalDate;

@RestController
@RequestMapping("/reports")
public class ReportController {

  private final TransactionRepository transactionRepository;

  public ReportController(TransactionRepository transactionRepository) {
    this.transactionRepository = transactionRepository;
    }

    @GetMapping("/budgets/{budgetId}/summary")
    public BudgetSummaryResponse budgetSummary(@PathVariable Long budgetId,
                                               @RequestParam(required = false) Integer year,
                                               @RequestParam(required = false) Integer month) {
        LocalDate now = LocalDate.now();
        int y = year != null ? year : now.getYear();
        int m = month != null ? month : now.getMonthValue();

        BigDecimal totalIncome = transactionRepository.totalIncomeByMonth(budgetId, y, m);
        BigDecimal totalExpense = transactionRepository.totalExpenseByMonth(budgetId, y, m);
        return new BudgetSummaryResponse(totalIncome, totalExpense, totalIncome.subtract(totalExpense));
    }

    @GetMapping("/budgets/{budgetId}/monthly")
    public MonthlySummaryResponse monthlySummary(@PathVariable Long budgetId,
                                                 @RequestParam int year,
                                                 @RequestParam int month,
                                                 @RequestParam(defaultValue = "1") int months) {
        BigDecimal monthIncome = transactionRepository.totalIncomeByMonth(budgetId, year, month);
        BigDecimal monthExpense = transactionRepository.totalExpenseByMonth(budgetId, year, month);
        BigDecimal multiplier = BigDecimal.valueOf(Math.max(months, 1));

        BigDecimal totalIncome = monthIncome.multiply(multiplier);
        BigDecimal totalExpense = monthExpense.multiply(multiplier);
        return new MonthlySummaryResponse(year, month, totalIncome, totalExpense, totalIncome.subtract(totalExpense));
    }
}
