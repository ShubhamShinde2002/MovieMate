package com.mtb.payment_service.dto.request;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class PaymentVerificationRequest {

    // Razorpay details
    private String razorpayOrderId;
    private String razorpayPaymentId;
    private String razorpaySignature;

    // Booking reference (comes from Booking Service)
    private Long bookingId;

    // Total amount paid
    private BigDecimal totalAmount;
}
