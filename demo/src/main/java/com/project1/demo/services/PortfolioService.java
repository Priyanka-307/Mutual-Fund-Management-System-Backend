package com.project1.demo.services;

 // Analytical Service for Portfolio Calculations.
 // Features:
 // 1. Individual Net Worth calculation based on current market NAV.
 // 2. Total Returns and P/L logic.
 // 3. Distributor Commission engine (Fixed 1% AUM model).

import com.project1.demo.entities.*;
import com.project1.demo.repositories.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PortfolioService {
    private final InvestmentRecordRepository recordRepo;
    private final UserRepository userRepo;

    public PortfolioService(InvestmentRecordRepository recordRepo, UserRepository userRepo) {
        this.recordRepo = recordRepo;
        this.userRepo = userRepo;
    }

    public Double calculateNetWorth(Long userId) {
        List<InvestmentRecord> records = recordRepo.findByUserId(userId);

        return records.stream().mapToDouble(r -> r.getUnits() * r.getFund().getCurrentNav()).sum();
    }

    public Double calculateTotalReturns(Long userId) {

        double currentVal = calculateNetWorth(userId);
        double invested = recordRepo.findByUserId(userId).stream().mapToDouble(InvestmentRecord::getAmount).sum();

        return currentVal - invested;
    }


    public Double calculateDistributorCommission(Long distributorId) {

        List<User> clients = userRepo.findAll().stream().filter(u -> u.getDistributor() != null && u.getDistributor().getId().equals(distributorId)).toList();
        double totalAUM = clients.stream().mapToDouble(client -> calculateNetWorth(client.getId())).sum();

        return totalAUM * 0.01;
    }
}
