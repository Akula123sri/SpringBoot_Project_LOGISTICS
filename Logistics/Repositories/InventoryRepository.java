package com.Logistics.Repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.stereotype.Repository;

import com.Logistics.Entities.Inventory;

import jakarta.persistence.LockModeType;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {

	  List<Inventory> findByWarehouse_Id(Long warehouseId);

	    List<Inventory> findByProduct_Id(Long productId);

		boolean existsByWarehouse_IdAndProduct_IdAndIdNot(Long warehouseId, Long productId, Long id);

		boolean existsByWarehouse_IdAndProduct_Id(Long warehouseId, Long productId);
		@Lock(LockModeType.PESSIMISTIC_WRITE)
		Optional<Inventory> findByWarehouse_IdAndProduct_Id(
		        Long warehouseId, Long productId);
}
