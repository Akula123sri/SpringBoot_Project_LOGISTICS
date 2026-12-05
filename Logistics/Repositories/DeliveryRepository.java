package com.Logistics.Repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Logistics.Entities.Delivery;

@Repository
public interface DeliveryRepository extends JpaRepository<Delivery, Long>{
	
	 Optional<Delivery> findByShipment_Id(Long shipmentId);
	 boolean existsByShipment_Id(Long shipmentId);

	 
	

}
