package com.project1.demo.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FundResponseDTO {
    private Long id;
    private String name;
    private Double currentNav;
    private String category;
}
