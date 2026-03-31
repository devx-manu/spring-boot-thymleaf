package com.example.boot_thymleaf.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.boot_thymleaf.dto.Product;


public interface ProductRepository extends JpaRepository<Product, Integer>{

}
