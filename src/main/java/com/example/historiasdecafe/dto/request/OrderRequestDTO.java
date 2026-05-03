package com.example.historiasdecafe.dto.request;

import lombok.Data;

@Data // Esto genera automáticamente Getters y Setters gracias a Lombok
public class OrderRequestDTO {
    private String title;
    private Double price;
    private Integer quantity;
}

