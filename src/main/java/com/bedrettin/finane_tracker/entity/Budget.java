package com.bedrettin.finane_tracker.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "budgets", uniqueConstraints = {
        @UniqueConstraint(columnNames = { "owner_id", "title" })
})
public class Budget {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 3)
    private String currency;

    @ManyToOne(optional = false)
    @JoinColumn(name = "owner_id")
    private Account owner;

    private LocalDateTime createdAt = LocalDateTime.now();
}