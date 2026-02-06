package com.mtb.payment_service.service;

import com.mtb.payment_service.dto.request.PaymentRequestDTO;
import com.mtb.payment_service.dto.response.PaymentResponseDTO;
import com.razorpay.RazorpayException;

public interface PaymentService {

    /**
     * Create Razorpay order for a booking
     */
    PaymentResponseDTO createOrder(
            PaymentRequestDTO request,
            String authorizationHeader
    ) throws RazorpayException;
}
