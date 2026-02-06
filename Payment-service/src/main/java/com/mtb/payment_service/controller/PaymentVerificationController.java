package com.mtb.payment_service.controller;

import java.nio.charset.StandardCharsets;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mtb.payment_service.dto.request.PaymentVerificationRequest;
import com.mtb.payment_service.dto.response.PaymentVerificationResponse;
import com.mtb.payment_service.entities.Payment;
import com.mtb.payment_service.entities.PaymentStatus;
import com.mtb.payment_service.repository.PaymentRepository;
import com.mtb.payment_service.security.JwtUtils;
import com.mtb.payment_service.utils.BaseResponse;
import com.mtb.payment_service.utils.GsUtils;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/payments/verify")
@RequiredArgsConstructor
public class PaymentVerificationController {

    @Value("${razorpay.keySecret}")
    private String razorpayKeySecret;

    private final PaymentRepository paymentRepository;
    private final JwtUtils jwtUtils;

    @PostMapping
    public ResponseEntity<BaseResponse> verifyPayment(
            @RequestHeader("Authorization") String authHeader,
            @RequestBody PaymentVerificationRequest request
    ) {
        try {
            Long userId =
                    jwtUtils.extractUserId(authHeader.substring(7));

            String payload =
                    request.getRazorpayOrderId()
                            + "|" +
                            request.getRazorpayPaymentId();

            String expectedSignature =
                    generateHmacSHA256(payload, razorpayKeySecret);

            // ❌ Signature mismatch → FAIL
            if (!expectedSignature.equals(request.getRazorpaySignature())) {

                savePayment(
                        request.getBookingId(),
                        userId,
                        request.getTotalAmount().doubleValue(), // ✅ FIX
                        PaymentStatus.FAILED
                );

                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body(GsUtils.getBaseResponse(
                                HttpStatus.BAD_REQUEST,
                                "Invalid payment signature"
                        ));
            }

            // ✅ SUCCESS
            savePayment(
                    request.getBookingId(),
                    userId,
                    request.getTotalAmount().doubleValue(), // ✅ FIX
                    PaymentStatus.SUCCESS
            );

            PaymentVerificationResponse response = new PaymentVerificationResponse();
            response.setBookingId(request.getBookingId());
            response.setStatus("SUCCESS");


            return ResponseEntity.ok(
                    GsUtils.getBaseResponse(HttpStatus.OK, response)
            );

        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(GsUtils.getBaseResponse(
                            HttpStatus.INTERNAL_SERVER_ERROR,
                            "Payment verification failed"
                    ));
        }
    }


    /* ===================== INTERNAL HELPERS ===================== */

    private void savePayment(
            Long bookingId,
            Long userId,
            Double amount,
            PaymentStatus status
    ) {
        paymentRepository.save(
                Payment.builder()
                        .bookingId(bookingId)
                        .userId(userId)
                        .amount(amount)
                        .status(status)
                        .build()
        );
    }

    private String generateHmacSHA256(String data, String key) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            SecretKeySpec secretKey =
                    new SecretKeySpec(
                            key.getBytes(StandardCharsets.UTF_8),
                            "HmacSHA256"
                    );
            mac.init(secretKey);

            byte[] hash = mac.doFinal(data.getBytes(StandardCharsets.UTF_8));

            StringBuilder hex = new StringBuilder();
            for (byte b : hash) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();

        } catch (Exception e) {
            throw new RuntimeException("HMAC generation failed", e);
        }
    }
}
