package com.automobile.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.automobile.dto.VehicleRequest;
import com.automobile.entities.Vehicle;
import com.automobile.service.VehicleService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/vehicles")
@RequiredArgsConstructor
public class VehicleController {

    private final VehicleService vehicleService;
    
    @PostMapping
    public ResponseEntity<?> addVehicle(@Valid @RequestBody VehicleRequest request) {

        try {

            Vehicle vehicle = new Vehicle();

            vehicle.setVname(request.getVname());
            vehicle.setCompany(request.getCompany());
            vehicle.setVnumber(request.getVnumber());
            vehicle.setVtype(request.getVtype());
            vehicle.setPurchaseDate(request.getPurchaseDate());

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(vehicleService.addVehicle(vehicle, request.getUid()));

        } catch (Exception e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());

        }
    }

}