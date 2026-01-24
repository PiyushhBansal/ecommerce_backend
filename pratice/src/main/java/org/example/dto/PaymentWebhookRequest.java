package org.example.dto;

import lombok.Data;

@Data
public class PaymentWebhookRequest {
    private String orderId;
    private String status; // Expecting "SUCCESS" or "FAILED"
    private String paymentId;
    private String signature; // Razorpay signature for verification
}