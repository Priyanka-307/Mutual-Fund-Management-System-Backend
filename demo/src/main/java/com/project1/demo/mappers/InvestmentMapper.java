package com.project1.demo.mappers;

import com.project1.demo.entities.InvestmentRecord;
import com.project1.demo.dtos.InvestmentResponseDTO;

public class InvestmentMapper {
    public static InvestmentResponseDTO toResponseDto(InvestmentRecord record) {
        InvestmentResponseDTO dto = new InvestmentResponseDTO();
        dto.setTransactionId(record.getId());
        dto.setFundName(record.getFund().getName());
        dto.setInvestedAmount(record.getAmount());
        dto.setUnitsAllocated(record.getUnits());
        dto.setStatus("SUCCESS");
        return dto;
    }
}
