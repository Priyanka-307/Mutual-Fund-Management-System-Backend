package com.project1.demo.entities;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "investment_records")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InvestmentRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private User user;

    @ManyToOne
    private MutualFund fund;

    private Double amount;
    private Double units;
    private String type;
    private LocalDateTime date = LocalDateTime.now();
}
