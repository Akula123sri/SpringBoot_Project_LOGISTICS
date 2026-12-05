package com.Logistics.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Logistics.Entities.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
	
	 boolean existsBySku(String sku);

}
