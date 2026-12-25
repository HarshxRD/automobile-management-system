package com.automobile.entities;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "vehicles")
@NoArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
@ToString(exclude = "user")
public class Vehicle extends BaseEntity {
	
	@NonNull
	@NotNull
	@ManyToOne
	@JoinColumn(name = "uid", nullable = false)
	private User user;
	
	@NonNull
	@NotBlank
	@Column(nullable = false)
	private String vname;

	@NonNull
	@NotNull
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Company company;

	@NonNull
	@NotBlank
	@Size(min = 10, max = 10)
	@Column(nullable = false, length = 10, unique = true)
	private String vnumber;

	@NonNull
	@NotBlank
	@Column(nullable = false)
	private String vtype;

	@NonNull
	@NotNull
	@Column(nullable = false, name = "purchase_date")
	private LocalDate purchaseDate;
}
