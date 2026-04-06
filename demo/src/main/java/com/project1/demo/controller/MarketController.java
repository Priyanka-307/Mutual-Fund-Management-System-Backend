package com.project1.demo.controller;

import java.util.List;

import com.project1.demo.dtos.FundResponseDTO;
import com.project1.demo.entities.MutualFund;
import com.project1.demo.mappers.MarketMapper;
import com.project1.demo.repositories.MutualFundRepository;
import com.project1.demo.services.MarketService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/market")
public class MarketController {

    private final MarketService marketService;
    private final MutualFundRepository fundRepo;

    public MarketController(MarketService marketService, MutualFundRepository fundRepo) {
        this.marketService = marketService;
        this.fundRepo = fundRepo;
    }


    @PreAuthorize("hasRole('ANALYST')")
    @PutMapping("/funds/{id}/update-nav")
    public ResponseEntity<FundResponseDTO> updateNav(@PathVariable Long id, @RequestBody Double newNav) {
        MutualFund updatedFund = marketService.updateFundNav(id, newNav);
        return ResponseEntity.ok(MarketMapper.toDto(updatedFund));
    }


    @GetMapping("/funds")
    public ResponseEntity<List<MutualFund>> getAllFunds() {
        return ResponseEntity.ok(fundRepo.findAll());
    }
}
