package com.automobile.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.automobile.entities.Vehicle;

public interface VehicleRepository extends JpaRepository<Vehicle, Long>{
	
	List<Vehicle> findByUser_Uname(String uname); 		//	One user can have multiple vehicles
	
	List<Vehicle> findByPurchaseDate(LocalDate purchaseDate);  //	Multiple vehicles can be purchased on the same date
	
	long deleteByUser_Uname(String uname); 		//	Returns the number of deleted records
	
}

