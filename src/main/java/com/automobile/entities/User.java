package com.automobile.entities;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "users")
@AttributeOverride(name = "id", column = @Column(name = "uid"))
@NoArgsConstructor
@RequiredArgsConstructor
@Getter
@Setter
@ToString(exclude = {"password" , "vehicles"})

public class User extends BaseEntity {
	
	@OneToMany(mappedBy = "user")
	private List<Vehicle> vehicles = new ArrayList<>();

    @NonNull
    @NotBlank
    @Column(nullable = false, length = 50, name = "uname")
    private String uname;

    @NonNull
    @NotBlank
    @Email
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @NonNull
    @NotBlank
    @Size(min = 6)
    @Column(nullable = false)
    private String password;

    @NonNull
    @NotBlank
    @Column(nullable = false, length = 50)
    private String city;

    @NonNull
    @NotBlank
    @Pattern(regexp = "\\d{10,}")
    @Column(nullable = false, length = 15, name = "contact_no")
    private String contactNo;

    @NonNull
    @NotNull
    @Column(nullable = false, name = "birth_date")
    private LocalDate birthDate;

}