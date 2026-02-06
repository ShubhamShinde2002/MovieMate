package com.mtb.payment_service.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class PaymentOrderResponseDTO {

    private String orderId;
    private Double amount;
    private String currency;
}
