package com.project1.demo.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InvestmentRequestDTO {
    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Fund ID is required")
    private Long fundId;

    @Min(value = 100, message = "Minimum investment amount is 100 Rs")
    private Double amount;

    @NotBlank(message = "Investment type (SIP/LUMPSUM) is required")
    private String type;
}
