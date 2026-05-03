package com.example.historiasdecafe.service;

import com.example.historiasdecafe.dto.request.OrderRequestDTO;
import com.mercadopago.MercadoPagoConfig;
import com.mercadopago.client.preference.PreferenceBackUrlsRequest;
import com.mercadopago.client.preference.PreferenceClient;
import com.mercadopago.client.preference.PreferenceItemRequest;
import com.mercadopago.client.preference.PreferenceRequest;
import com.mercadopago.exceptions.MPApiException;
import com.mercadopago.resources.preference.Preference;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class PaymentService {

    // Trae el token desde application.properties
    @Value("${mercadopago.access.token}")
    private String accessToken;
    public String createPaymentPreference(OrderRequestDTO orderRequest) {
        try {
            MercadoPagoConfig.setAccessToken(accessToken);

            // 1. Crear el ítem
            PreferenceItemRequest itemRequest = PreferenceItemRequest.builder()
                    .title(orderRequest.getTitle())
                    .quantity(orderRequest.getQuantity())
                    .unitPrice(new BigDecimal(orderRequest.getPrice().toString()))
                    .currencyId("COP")
                    .build();

            List<PreferenceItemRequest> items = new ArrayList<>();
            items.add(itemRequest);

            // 2. URLs de retorno (simplificadas sin auto-return por ahora)
            PreferenceBackUrlsRequest backUrls = PreferenceBackUrlsRequest.builder()
                    .success("https://google.com") // URL de prueba externa
                    .pending("https://google.com")
                    .failure("https://google.com")
                    .build();

            // 3. Petición de preferencia
            PreferenceRequest preferenceRequest = PreferenceRequest.builder()
                    .items(items)
                    .backUrls(backUrls)
                    .build();

            PreferenceClient client = new PreferenceClient();
            Preference preference = client.create(preferenceRequest);

            return preference.getInitPoint();

        } catch (MPApiException e) {
            System.err.println("Causa exacta: " + e.getApiResponse().getContent());
            return "Error MP: " + e.getApiResponse().getContent();
        } catch (Exception e) {
            return "Error: " + e.getMessage();
        }
    }



}
