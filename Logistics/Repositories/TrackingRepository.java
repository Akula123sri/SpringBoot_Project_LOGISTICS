package com.Logistics.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Logistics.Entities.Tracking;

@Repository
public interface TrackingRepository extends JpaRepository<Tracking, Long>{
	
	 List<Tracking> findByShipment_Id(Long shipmentId);

}
