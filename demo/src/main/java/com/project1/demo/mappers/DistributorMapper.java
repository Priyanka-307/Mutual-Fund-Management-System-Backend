package com.project1.demo.mappers;

import com.project1.demo.entities.User;
import com.project1.demo.dtos.ClientSummaryDTO;
import com.project1.demo.dtos.DistributorDashboardDTO;
import java.util.List;

public class DistributorMapper {
    public static ClientSummaryDTO toClientSummary(User client, Double netWorth) {
        ClientSummaryDTO dto = new ClientSummaryDTO();
        dto.setClientId(client.getId());
        dto.setClientName(client.getUsername());
        dto.setClientNetWorth(netWorth);
        return dto;
    }

    public static DistributorDashboardDTO toDashboard(List<ClientSummaryDTO> clients) {
        DistributorDashboardDTO dto = new DistributorDashboardDTO();
        dto.setClients(clients);
        dto.setTotalClients(clients.size());

        double totalAUM = clients.stream().mapToDouble(ClientSummaryDTO::getClientNetWorth).sum();
        dto.setTotalAUM(totalAUM);
        dto.setEstimatedCommission(totalAUM * 0.01);

        return dto;
    }
}
