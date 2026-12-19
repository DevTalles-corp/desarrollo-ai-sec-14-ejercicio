package com.devtalles.rental.rental.mapper;

import com.devtalles.rental.rental.dto.RentalRequest;
import com.devtalles.rental.rental.dto.RentalResponse;
import com.devtalles.rental.rental.model.PricingMode;
import com.devtalles.rental.rental.model.Rental;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class RentalMapper {

	public Rental toEntity(RentalRequest request, PricingMode pricingMode, BigDecimal amount) {
		Rental rental = new Rental();
		rental.setEquipmentId(request.equipmentId());
		rental.setCustomerName(request.customerName());
		rental.setCustomerDocument(request.customerDocument());
		rental.setStartDate(request.startDate());
		rental.setEndDate(request.endDate());
		rental.setPricingMode(pricingMode);
		rental.setAmount(amount);
		return rental;
	}

	public RentalResponse toResponse(Rental rental) {
		return new RentalResponse(
			rental.getId(),
			rental.getEquipmentId(),
			rental.getCustomerName(),
			rental.getCustomerDocument(),
			rental.getStartDate(),
			rental.getEndDate(),
			rental.getPricingMode(),
			rental.getAmount()
		);
	}
}
