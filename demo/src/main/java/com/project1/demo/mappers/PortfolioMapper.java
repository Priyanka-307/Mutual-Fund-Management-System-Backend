package com.project1.demo.mappers;

import com.project1.demo.dtos.PortfolioSummaryDTO;
import com.project1.demo.dtos.InvestmentResponseDTO;
import java.util.List;

public class PortfolioMapper {
    public static PortfolioSummaryDTO toSummaryDto(Double totalInvested, Double currentValue, List<InvestmentResponseDTO> history) {
        PortfolioSummaryDTO dto = new PortfolioSummaryDTO();
        dto.setTotalInvested(totalInvested);
        dto.setCurrentValue(currentValue);

        double returns = currentValue - totalInvested;
        dto.setTotalReturns(returns);


        if (totalInvested > 0) {
            dto.setReturnsPercentage((returns / totalInvested) * 100);
        } else {
            dto.setReturnsPercentage(0.0);
        }

        dto.setRecentTransactions(history);
        return dto;
    }
}
