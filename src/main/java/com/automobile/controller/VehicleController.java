package com.automobile.controller;

import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.automobile.custom.exceptions.ResourceNotFoundException;
import com.automobile.dto.VehicleRequest;
import com.automobile.dto.VehicleSoldResponse;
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

        } catch (ResourceNotFoundException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());

        }
    }
    
    @DeleteMapping("/user/{uname}")
    public ResponseEntity<?> deleteVehicles(@PathVariable String uname) {

        try {

            return ResponseEntity.ok(
                    vehicleService.deleteVehiclesByUserName(uname));

        } catch (ResourceNotFoundException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
    
    @GetMapping("/user/{uname}")
    public ResponseEntity<?> getVehiclesByUser(@PathVariable String uname) {

        try {

            return ResponseEntity.ok(
                    vehicleService.getVehiclesByUserName(uname));

        } catch (ResourceNotFoundException e) {

            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }
    
    @GetMapping("/sold")
    public ResponseEntity<?> getSoldVehicles(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        List<Vehicle> vehicles = vehicleService.getVehiclesByPurchaseDate(date);

        if (vehicles.isEmpty())
            return ResponseEntity.ok("No vehicles sold on " + date);

        List<VehicleSoldResponse> response = new ArrayList<>();

        for (Vehicle v : vehicles) {
 
            response.add(new VehicleSoldResponse(
                    v.getVname(),
                    v.getUser().getUname()));

        }

        return ResponseEntity.ok(response);
    }
    

}