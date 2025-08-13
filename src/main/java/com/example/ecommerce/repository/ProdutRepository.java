package com.example.ecommerce.repository;

import com.example.ecommerce.model.Product;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutRepository extends JpaRepository<Product, Long>{
	 List<Product> findByName(String name);
	
}
