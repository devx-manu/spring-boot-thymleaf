package com.example.boot_thymleaf.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.example.boot_thymleaf.dto.Product;
import com.example.boot_thymleaf.service.ProductService;


@Controller
public class ProductController {
	
	@GetMapping("/nf")
	public String abc() {
		return "NewFile";
	}
	
	@Autowired
	ModelAndView modelAndView;
	
	@Autowired
	ProductService productService;

	@PostMapping("/insert")
	@ResponseBody
	public String insert(@ModelAttribute Product student) {
		return productService.insert(student);
	}

	@GetMapping("/fid")
	public void fetchById(@RequestParam int id) {

	}

	@GetMapping("/fall")
	public ModelAndView fetchAll() {
    List<Product> list=productService.fetchAll();
    modelAndView.addObject("data", list);
    modelAndView.setViewName("FetchAll.html");
    return modelAndView;
    
	}

	public void deleteById() {

	}

	public void deleteAll() {

	}

	public void updateById() {

	}
}
