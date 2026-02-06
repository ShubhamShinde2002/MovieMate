package com.mtb.payment_service.controller;

import com.mtb.payment_service.dto.request.PaymentRequestDTO;
import com.mtb.payment_service.dto.response.PaymentOrderResponseDTO;
import com.mtb.payment_service.security.JwtUtils;
import com.mtb.payment_service.utils.BaseResponse;
import com.mtb.payment_service.utils.GsUtils;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import lombok.RequiredArgsConstructor;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    @Value("${razorpay.keyId}")
    private String razorpayKeyId;

    @Value("${razorpay.keySecret}")
    private String razorpayKeySecret;

    private final JwtUtils jwtUtils;

    /* ===================== CREATE RAZORPAY ORDER ===================== */

    @PostMapping("/create-order")
    public ResponseEntity<BaseResponse> createOrder(
            @RequestHeader("Authorization") String authHeader,
            @RequestBody PaymentRequestDTO dto
    ) throws RazorpayException {

        // Extract user (for audit / validation)
        Long userId =
                jwtUtils.extractUserId(authHeader.substring(7));

        // Razorpay client
        RazorpayClient razorpayClient =
                new RazorpayClient(razorpayKeyId, razorpayKeySecret);

        JSONObject options = new JSONObject();
        options.put("amount", dto.getAmount() * 100); // rupees → paise
        options.put("currency", "INR");
        options.put("receipt", "booking_" + dto.getBookingId());

        Order order = razorpayClient.orders.create(options);

        PaymentOrderResponseDTO response =
                PaymentOrderResponseDTO.builder()
                        .orderId(order.get("id"))
                        .amount(dto.getAmount())
                        .currency("INR")
                        .build();

        return ResponseEntity.ok(
                GsUtils.getBaseResponse(HttpStatus.OK, response)
        );
    }
}
