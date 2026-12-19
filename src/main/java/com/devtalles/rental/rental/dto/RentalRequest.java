package com.devtalles.rental.rental.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record RentalRequest(
	@NotNull(message = "no debe ser nulo")
	Long equipmentId,

	@NotBlank(message = "no debe estar vacío")
	@Size(max = 100, message = "no debe superar los 100 caracteres")
	String customerName,

	@NotBlank(message = "no debe estar vacío")
	@Size(max = 20, message = "no debe superar los 20 caracteres")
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
