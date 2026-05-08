package com.example.historiasdecafe.controller;

import com.example.historiasdecafe.dto.request.OrderRequestDTO;
import com.example.historiasdecafe.dto.response.PaymentResponseDTO;
import com.example.historiasdecafe.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController // Indica que esta clase es un controlador API REST
@RequestMapping("/api/payments") // La URL base será http://localhost:8080/api/payments
@CrossOrigin(origins = {"http://localhost:5173",
        "https://proyecto-historiasdecafe-frontend-vue-1.onrender.com"}) // Permite que tu Vue (puerto 5173) se conecte
public class PaymentController {

    @Autowired // Inyecta automáticamente la lógica del servicio
    private PaymentService paymentService;

    @PostMapping("/create-preference") // Endpoint para crear el pago
    public ResponseEntity<PaymentResponseDTO> create(@RequestBody OrderRequestDTO orderRequest) {

        // Llamamos al servicio para obtener la URL de Mercado Pago
        String initPoint = paymentService.createPaymentPreference(orderRequest);

        // Retornamos la respuesta profesionalmente en el DTO de respuesta
        return ResponseEntity.ok(new PaymentResponseDTO(initPoint));
    }
}

