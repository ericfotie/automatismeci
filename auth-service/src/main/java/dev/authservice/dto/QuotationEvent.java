package dev.authservice.dto;

public record QuotationEvent(
        Long quotationId,
        String customerEmail,
        String customerName,
        Double totalAmount,
        String status // "CREATED", "VALIDATED", "REJECTED"
) {
}
