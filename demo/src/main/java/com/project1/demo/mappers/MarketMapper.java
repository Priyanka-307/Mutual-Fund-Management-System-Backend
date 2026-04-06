package com.project1.demo.mappers;

import com.project1.demo.dtos.FundResponseDTO;
import com.project1.demo.entities.MutualFund;

public class MarketMapper {
    public static FundResponseDTO toDto(MutualFund fund) {
        FundResponseDTO dto = new FundResponseDTO();
        dto.setId(fund.getId());
        dto.setName(fund.getName());
        dto.setCurrentNav(fund.getCurrentNav());
        dto.setCategory(fund.getCategory());
        return dto;
    }
}
