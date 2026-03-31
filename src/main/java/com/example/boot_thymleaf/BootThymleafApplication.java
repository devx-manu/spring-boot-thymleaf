package com.example.boot_thymleaf;

import java.beans.BeanProperty;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.servlet.ModelAndView;

@SpringBootApplication
public class BootThymleafApplication {

	public static void main(String[] args) {
		SpringApplication.run(BootThymleafApplication.class, args);
	}

	@Bean
	ModelAndView modelAndView() {
		return new ModelAndView();
	}
}
