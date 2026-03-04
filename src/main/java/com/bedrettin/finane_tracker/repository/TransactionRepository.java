package com.bedrettin.finane_tracker.repository;

import com.bedrettin.finane_tracker.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    @Query("""
            select coalesce(sum(t.amount), 0)
            from Transaction t
            where t.budget.id = :budgetId
              and t.category.txType = com.bedrettin.finane_tracker.enums.TxType.INCOME
            """)
    BigDecimal totalIncome(@Param("budgetId") Long budgetId);

    @Query("""
            select coalesce(sum(t.amount), 0)
            from Transaction t
            where t.budget.id = :budgetId
              and t.category.txType = com.bedrettin.finane_tracker.enums.TxType.EXPENSE
            """)
    BigDecimal totalExpense(@Param("budgetId") Long budgetId);

    @Query("""
            select coalesce(sum(t.amount), 0)
            from Transaction t
            where t.budget.id = :budgetId
              and function('year', t.createdAt) = :year
              and function('month', t.createdAt) = :month
              and t.category.txType = com.bedrettin.finane_tracker.enums.TxType.INCOME
            """)
    BigDecimal totalIncomeByMonth(@Param("budgetId") Long budgetId,
                                  @Param("year") int year,
                                  @Param("month") int month);

    @Query("""
            select coalesce(sum(t.amount), 0)
            from Transaction t
            where t.budget.id = :budgetId
              and function('year', t.createdAt) = :year
              and function('month', t.createdAt) = :month
              and t.category.txType = com.bedrettin.finane_tracker.enums.TxType.EXPENSE
            """)
    BigDecimal totalExpenseByMonth(@Param("budgetId") Long budgetId,
                                   @Param("year") int year,
                                   @Param("month") int month);
}
