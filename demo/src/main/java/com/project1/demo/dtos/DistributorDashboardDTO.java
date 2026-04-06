package com.project1.demo.dtos;

import java.util.List;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DistributorDashboardDTO {
    private Integer totalClients;
    private Double totalAUM;
    private Double estimatedCommission;
    private List<ClientSummaryDTO> clients;
}
