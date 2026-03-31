package com.example.boot_thymleaf.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.boot_thymleaf.dto.Product;
import com.example.boot_thymleaf.repository.ProductRepository;


@Service
public class ProductService {
	@Autowired
	ProductRepository productRepository;
	
	public String insert(Product product) {
		productRepository.save(product);
		return "data inserted";
	}

	public List<Product> fetchAll() {
		return productRepository.findAll();
		
	}
}
