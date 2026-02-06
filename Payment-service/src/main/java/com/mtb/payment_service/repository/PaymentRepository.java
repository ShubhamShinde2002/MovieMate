package com.mtb.payment_service.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mtb.payment_service.entities.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    // Get all payments of a user
    List<Payment> findByUserId(Long userId);

    // Get payments for a booking
    List<Payment> findByBookingId(Long bookingId);

    // Check if a payment with Razorpay paymentId already exists (idempotency)
    Optional<Payment> findByRazorpayPaymentId(String razorpayPaymentId);

    // Check payment for a booking + Razorpay order
    Optional<Payment> findByBookingIdAndRazorpayOrderId(
            Long bookingId,
            String razorpayOrderId
    );
}
