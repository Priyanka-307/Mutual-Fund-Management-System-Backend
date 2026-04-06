package com.project1.demo.services;


 // Core Service for Investment Management.
 // Logic: Calculates units by dividing the invested amount by the current NAV.
 // Persistence: Saves individual investment records for historical tracking.


import java.util.List;

import com.project1.demo.entities.InvestmentRecord;
import com.project1.demo.entities.MutualFund;
import com.project1.demo.entities.User;
import com.project1.demo.repositories.InvestmentRecordRepository;
import com.project1.demo.repositories.MutualFundRepository;
import com.project1.demo.repositories.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class InvestmentService {

    private final InvestmentRecordRepository recordRepo;
    private final UserRepository userRepo;
    private final MutualFundRepository fundRepo;

    public InvestmentService(InvestmentRecordRepository recordRepo, UserRepository userRepo, MutualFundRepository fundRepo) {
        this.recordRepo = recordRepo;
        this.userRepo = userRepo;
        this.fundRepo = fundRepo;
    }

    public InvestmentRecord buyFund(Long userId, Long fundId, Double amount, String type) {
        User user = userRepo.findById(userId).orElseThrow();
        MutualFund fund = fundRepo.findById(fundId).orElseThrow();

        InvestmentRecord record = new InvestmentRecord();
        record.setUser(user);
        record.setFund(fund);
        record.setAmount(amount);

        record.setUnits(amount/fund.getCurrentNav());
        record.setType(type);

        return recordRepo.save(record);
    }

    public List<InvestmentRecord> getUserHistory(Long userId) {
        return recordRepo.findByUserId(userId);
    }
}
