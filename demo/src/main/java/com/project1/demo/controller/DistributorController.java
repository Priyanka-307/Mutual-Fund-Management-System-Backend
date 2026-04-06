package com.project1.demo.controller;

import java.util.List;

import com.project1.demo.dtos.ClientSummaryDTO;
import com.project1.demo.dtos.DistributorDashboardDTO;
import com.project1.demo.entities.User;
import com.project1.demo.mappers.DistributorMapper;
import com.project1.demo.repositories.UserRepository;
import com.project1.demo.services.PortfolioService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/distributor")
public class DistributorController {
    private final PortfolioService portfolioService;
    private final UserRepository userRepo;

    public DistributorController(PortfolioService portfolioService, UserRepository userRepo) {
        this.portfolioService = portfolioService;
        this.userRepo = userRepo;
    }

    @PreAuthorize("hasRole('DISTRIBUTOR')")
    @GetMapping("/dashboard/{distributorId}")
    public ResponseEntity<DistributorDashboardDTO> getDashboard(@PathVariable Long distributorId) {

        List<User> clients = userRepo.findAll().stream().filter(u -> u.getDistributor() != null && u.getDistributor().getId().equals(distributorId)).toList();

        List<ClientSummaryDTO> clientDTOs = clients.stream().map(c -> DistributorMapper.toClientSummary(c, portfolioService.calculateNetWorth(c.getId()))).toList();

        return ResponseEntity.ok(DistributorMapper.toDashboard(clientDTOs));
    }
}
