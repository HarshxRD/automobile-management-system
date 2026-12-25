package com.automobile.service;

import java.time.LocalDate;
import java.util.List;

import com.automobile.entities.Vehicle;

public interface VehicleService {

	//Register a new vehicle under a user
    String addVehicle(Vehicle vehicle, Long uid); 
    
    //	Delete all vehicles belonging to a username
    String deleteVehiclesByUserName(String uname);

    //	Fetch vehicles belonging to a username
    List<Vehicle> getVehiclesByUserName(String uname);

    //Fetch vehicles purchased on a particular date
    List<Vehicle> getVehiclesByPurchaseDate(LocalDate date);

}