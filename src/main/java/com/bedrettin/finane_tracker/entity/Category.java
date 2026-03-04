package com.bedrettin.finane_tracker.entity;

import com.bedrettin.finane_tracker.enums.TxType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "categories", uniqueConstraints = {
        @UniqueConstraint(columnNames = { "budget_id", "title", "tx_type" })
})
public class Category {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "budget_id")
    private Budget budget;

    @Column(nullable = false)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(name = "tx_type", nullable = false)
    private TxType txType;

    private String icon;

    private LocalDateTime createdAt = LocalDateTime.now();
}