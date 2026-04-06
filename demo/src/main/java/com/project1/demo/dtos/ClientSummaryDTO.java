package com.project1.demo.dtos;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ClientSummaryDTO {
    private Long clientId;
    private String clientName;
    private Double clientNetWorth;
}
