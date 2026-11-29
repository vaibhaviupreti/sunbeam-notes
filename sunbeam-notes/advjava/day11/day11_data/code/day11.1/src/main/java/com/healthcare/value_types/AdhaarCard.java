package com.healthcare.value_types;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


//Lombok annotations
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
//to declare the class as the composite value type  - doesn't have its own identity, table , contents atre added in the owning entity
@Embeddable
public class AdhaarCard {
	@Column(name = "card_number", unique = true, length = 20)
	private String cardNumber;
	@Column(length = 40)
	private String location;
	@Column(name="creation_date")
	private LocalDate creationDate;
}
