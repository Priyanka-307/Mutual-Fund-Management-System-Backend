package com.project1.demo.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InvestmentResponseDTO {
    private Long transactionId;
    private String fundName;
    private Double investedAmount;
    private Double unitsAllocated;
    private String status = "SUCCESS";
}
