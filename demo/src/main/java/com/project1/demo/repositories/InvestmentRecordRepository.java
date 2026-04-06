package com.project1.demo.repositories;

import com.project1.demo.entities.InvestmentRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface InvestmentRecordRepository extends JpaRepository<InvestmentRecord, Long> {
    List<InvestmentRecord> findByUserId(Long userId);
}
