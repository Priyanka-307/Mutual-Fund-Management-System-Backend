package com.project1.demo.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class FundUpdateDTO {
    private Double newNav;
    private String updatedBy;
}
