package com.mtb.payment_service.service.impl;

import java.math.BigDecimal;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.mtb.payment_service.dto.request.PaymentRequestDTO;
import com.mtb.payment_service.dto.response.PaymentResponseDTO;
import com.mtb.payment_service.security.JwtUtils;
import com.mtb.payment_service.service.PaymentService;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    @Value("${razorpay.keyId}")
    private String razorpayKeyId;

    @Value("${razorpay.keySecret}")
    private String razorpayKeySecret;

    private final JwtUtils jwtUtils;

    @Override
    public PaymentResponseDTO createOrder(
            PaymentRequestDTO dto,
            String authHeader
    ) throws RazorpayException {

        // (Optional) Extract userId for audit/logging
        Long userId =
                jwtUtils.extractUserId(authHeader.substring(7));

        // Convert rupees → paise (Razorpay requirement)
        long amountInPaise =
               BigDecimal.valueOf(dto.getAmount())
                        .multiply(BigDecimal.valueOf(100))
                        .longValue();

        // Create Razorpay order
        RazorpayClient client =
                new RazorpayClient(razorpayKeyId, razorpayKeySecret);

        JSONObject options = new JSONObject();
        options.put("amount", amountInPaise);
        options.put("currency", "INR");
        options.put("receipt", "booking_" + dto.getBookingId());

        Order order = client.orders.create(options);

        return PaymentResponseDTO.builder()
                .orderId(order.get("id"))
                .amount(amountInPaise)
                .currency("INR")
                .razorpayKey(razorpayKeyId)
                .build();
    }
}
