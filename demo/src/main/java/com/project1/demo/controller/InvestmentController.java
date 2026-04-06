package com.project1.demo.controller;

 // REST Controller layer: Acts as the entry point for API requests.
 // Handles HTTP mappings and delegates business logic to the Service layer.
 // Secured via @PreAuthorize to ensure role-specific access control.

import com.project1.demo.dtos.InvestmentRequestDTO;
import com.project1.demo.dtos.InvestmentResponseDTO;
import com.project1.demo.entities.InvestmentRecord;
import com.project1.demo.mappers.InvestmentMapper;
import com.project1.demo.services.InvestmentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/investments")
public class InvestmentController {
    private final InvestmentService investmentService;

    public InvestmentController(InvestmentService investmentService) {
        this.investmentService = investmentService;
    }

    @PreAuthorize("hasRole('INVESTOR')")
    @PostMapping("/buy")
    public ResponseEntity<InvestmentResponseDTO> buy(@Valid @RequestBody InvestmentRequestDTO request) {
        InvestmentRecord record = investmentService.buyFund(request.getUserId(), request.getFundId(), request.getAmount(), request.getType());
        return ResponseEntity.ok(InvestmentMapper.toResponseDto(record));
    }

    @PreAuthorize("hasRole('INVESTOR')")
    @GetMapping("/history/{userId}")
    public ResponseEntity<List<InvestmentResponseDTO>> getHistory(@PathVariable Long userId) {
        List<InvestmentRecord> history = investmentService.getUserHistory(userId);
        List<InvestmentResponseDTO> dtos = history.stream().map(InvestmentMapper::toResponseDto).toList();
        return ResponseEntity.ok(dtos);
    }
}