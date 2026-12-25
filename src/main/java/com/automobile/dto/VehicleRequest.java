package com.automobile.dto;

import java.time.LocalDate;

import com.automobile.entities.Company;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VehicleRequest {

    @NotBlank
    private String vname;

    @NotNull
    private Company company;

    @NotBlank
    @Size(min = 10, max = 10)
    @Pattern(regexp = "\\d{10}")
    private String vnumber;

    @NotBlank
    private String vtype;

    @NotNull
    private Long uid;

    @NotNull
    private LocalDate purchaseDate;

}