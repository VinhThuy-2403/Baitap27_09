package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import com.example.demo.entity.Product;


public interface ProductRepository extends JpaRepository<Product, Long> {
	  List<Product> findAllByOrderByPriceAsc();
	  List<Product> findByCategory_Id(Long categoryId);
	}