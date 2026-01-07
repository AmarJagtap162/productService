package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductResponse;
import com.example.demo.service.ProductService;

@RestController
@RequestMapping("/product")
public class ProductController {

	@Autowired
	private ProductService productService;
	
	@PostMapping
	ResponseEntity<Long> addProduct(@RequestBody ProductRequest productRequest){
	long productId = productService.addProduct(productRequest);
		return new ResponseEntity<>(productId, HttpStatus.CREATED);
		
	}
	
	@GetMapping("/{id}")
	ResponseEntity<ProductResponse> getProductById(@PathVariable Integer id){
		return new ResponseEntity<ProductResponse>(productService.getProductById(id), HttpStatus.OK);
	}
	
	@PutMapping("/reduceQuantity/{id}/{quantity}")
	ResponseEntity<Void> reduceQuantity(@PathVariable Integer id,@PathVariable Integer quantity){
		productService.reduceQuantity(id,quantity);
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
}
