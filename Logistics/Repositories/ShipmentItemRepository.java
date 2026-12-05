package com.Logistics.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Logistics.Entities.ShipmentItem;

@Repository
public interface ShipmentItemRepository extends JpaRepository<ShipmentItem, Long> {

	 List<ShipmentItem> findByShipment_Id(Long shipmentId);

	    boolean existsByShipment_IdAndProduct_Id(Long shipmentId, Long productId);

	    boolean existsByShipment_IdAndProduct_IdAndIdNot(
	            Long shipmentId,
	            Long productId,
	            Long id
	    );
}
