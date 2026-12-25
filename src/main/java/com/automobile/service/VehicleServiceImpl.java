package com.automobile.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import com.automobile.custom.exceptions.ResourceNotFoundException;
import com.automobile.entities.User;
import com.automobile.entities.Vehicle;
import com.automobile.repository.UserRepository;
import com.automobile.repository.VehicleRepository;

import lombok.RequiredArgsConstructor; 

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {

    private final UserRepository userRepository;
    private final VehicleRepository vehicleRepository;

    @Override
    @Transactional
    public String addVehicle(Vehicle vehicle, Long uid) {

        User user = userRepository.findById(uid)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid User ID"));

        vehicle.setUser(user);

        Vehicle savedVehicle = vehicleRepository.save(vehicle);

        return "Vehicle added successfully with ID " + savedVehicle.getId();
    }

    @Override
    @Transactional
    public String deleteVehiclesByUserName(String uname) {

        if (!userRepository.existsByUname(uname))
            throw new ResourceNotFoundException("User not found");

        long count = vehicleRepository.deleteByUser_Uname(uname);

        if (count == 0)
            return "No vehicles found for user " + uname;

        return count + " vehicles deleted successfully";
    }

    @Override
    public List<Vehicle> getVehiclesByUserName(String uname) {

        if (!userRepository.existsByUname(uname))
            throw new ResourceNotFoundException("User not found");

        return vehicleRepository.findByUser_Uname(uname);
    }

    @Override
    public List<Vehicle> getVehiclesByPurchaseDate(LocalDate date) {

        return vehicleRepository.findByPurchaseDate(date);
    }

}