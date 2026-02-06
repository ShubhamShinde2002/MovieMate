package com.mtb.payment_service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class PaymentResponseDTO {

    // Razorpay order id
    private String orderId;

    // Amount in paise (Razorpay requirement)
    private Long amount;

    // Currency (INR)
    private String currency;

    // Razorpay public key (safe to expose)
    private String razorpayKey;
}
