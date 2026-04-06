package com.project1.demo.services;

 // Market Data Hub.
 // Dual-Mode Logic:
 // - Manual: Allows Analysts to override prices for demo/corporate actions.
 // - Automated: Fetches real-time data from external REST APIs (MFapi.in).

import com.project1.demo.dtos.MFApiResponseDTO;
import com.project1.demo.entities.MutualFund;
import com.project1.demo.repositories.MutualFundRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Service
public class MarketService {
    private final MutualFundRepository fundRepo;
    private final RestTemplate restTemplate;

    public MarketService(MutualFundRepository fundRepo, RestTemplate restTemplate) {
        this.fundRepo = fundRepo;
        this.restTemplate = restTemplate;
    }

    public MutualFund updatePrice(Long fundId, Double newNav) {
        MutualFund fund = fundRepo.findById(fundId).orElseThrow();
        fund.setCurrentNav(newNav);
        return fundRepo.save(fund);
    }

    public MutualFund updateFundNav(Long fundId, Double newNav) {
        MutualFund fund = fundRepo.findById(fundId).orElseThrow(() -> new RuntimeException("Fund not found"));
        fund.setCurrentNav(newNav);
        return fundRepo.save(fund);
    }

    public void syncLiveNav(Long fundId) {
        MutualFund fund = fundRepo.findById(fundId).orElseThrow();
        if (fund.getExternalSchemeCode() == null) return;

        String url = "https://api.mfapi.in/mf/" + fund.getExternalSchemeCode() + "/latest";

        try {
            MFApiResponseDTO response = restTemplate.getForObject(url, MFApiResponseDTO.class);
            if (response != null && !response.getData().isEmpty()) {
                String latestNav = response.getData().get(0).getNav();
                fund.setCurrentNav(Double.parseDouble(latestNav));
                fundRepo.save(fund);
                System.out.println("Updated " + fund.getName() + " to NAV: " + latestNav);
            }
        } catch (Exception e) {
            System.err.println("Failed to sync NAV for: " + fund.getName());
        }
    }

    @Scheduled(fixedRate = 1800000) // Runs every 30 minutes (1800000ms)
    public void autoSyncAllFunds() {
        List<MutualFund> allFunds = fundRepo.findAll();
        for (MutualFund fund : allFunds) {
            if (fund.getExternalSchemeCode() != null) {
                syncLiveNav(fund.getId());
            }
        }
    }
}
