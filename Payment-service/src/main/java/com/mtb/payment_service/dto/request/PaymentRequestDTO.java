package com.mtb.payment_service.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PaymentRequestDTO {

    private Long bookingId;
    private Double amount;   // in rupees
}
