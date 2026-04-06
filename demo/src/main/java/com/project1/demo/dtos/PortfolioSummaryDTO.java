package com.project1.demo.dtos;

import java.util.List;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PortfolioSummaryDTO {
    private Double totalInvested;
    private Double currentValue;
    private Double totalReturns;
    private Double returnsPercentage;
    private List<InvestmentResponseDTO> recentTransactions;
}
