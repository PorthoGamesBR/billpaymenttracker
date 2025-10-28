package com.porto.paineldecontas.web.dto;

import com.porto.paineldecontas.web.model.StatusConta;

public record CreateContaMesDto(String name, Integer month, Integer year, StatusConta statusConta) {
    
}
