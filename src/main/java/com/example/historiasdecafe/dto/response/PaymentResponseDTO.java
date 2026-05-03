package com.example.historiasdecafe.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor // Genera el constructor para: new PaymentResponseDTO(initPoint)
public class PaymentResponseDTO {
    private String initPoint;
}

