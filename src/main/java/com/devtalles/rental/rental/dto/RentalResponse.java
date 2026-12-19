package com.devtalles.rental.rental.dto;

import com.devtalles.rental.rental.model.PricingMode;

import java.math.BigDecimal;
import java.time.LocalDate;

public record RentalResponse(
	Long id,
	Long equipmentId,
	String customerName,
	String customerDocument,
	LocalDate startDate,
	LocalDate endDate,
	PricingMode pricingMode,
	BigDecimal amount
) {
}
