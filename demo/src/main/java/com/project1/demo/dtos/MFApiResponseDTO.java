package com.project1.demo.dtos;

import lombok.Data;

import java.util.List;

@Data
public class MFApiResponseDTO {
    private String status;
    private List<MFDataDTO> data;
}
