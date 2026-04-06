package com.project1.demo.controller;

import java.util.List;

import com.project1.demo.dtos.InvestmentResponseDTO;
import com.project1.demo.dtos.PortfolioSummaryDTO;
import com.project1.demo.entities.InvestmentRecord;
import com.project1.demo.mappers.InvestmentMapper;
import com.project1.demo.mappers.PortfolioMapper;
import com.project1.demo.services.InvestmentService;
import com.project1.demo.services.PortfolioService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/portfolio")
public class PortfolioController {
    private final PortfolioService portfolioService;
    private final InvestmentService investmentService;

    public PortfolioController(PortfolioService portfolioService, InvestmentService investmentService) {
        this.portfolioService = portfolioService;
        this.investmentService = investmentService;
    }

    @PreAuthorize("hasRole('INVESTOR')")
    @GetMapping("/summary/{userId}")
    public ResponseEntity<PortfolioSummaryDTO> getSummary(@PathVariable Long userId) {
        Double netWorth = portfolioService.calculateNetWorth(userId);
        Double invested = investmentService.getUserHistory(userId).stream().mapToDouble(InvestmentRecord::getAmount).sum();

        List<InvestmentResponseDTO> history = investmentService.getUserHistory(userId).stream().map(InvestmentMapper::toResponseDto).toList();

        return ResponseEntity.ok(PortfolioMapper.toSummaryDto(invested, netWorth, history));
    }
}
