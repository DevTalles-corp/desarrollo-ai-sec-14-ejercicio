package com.devtalles.rental.rental.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record RentalRequest(
	@NotNull(message = "no debe ser nulo")
	Long equipmentId,

	String customerName,

	String customerDocument,

	@NotNull(message = "no debe ser nula")
	@FutureOrPresent(message = "no puede ser anterior a hoy")
	LocalDate startDate,

	@NotNull(message = "no debe ser nula")
	LocalDate endDate
) {

	@AssertTrue(message = "no puede ser anterior a la fecha de inicio")
	public boolean isEndDateValid() {
		return startDate == null || endDate == null || !endDate.isBefore(startDate);
	}
}
