package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductResponse;
import com.example.demo.entity.Product;

public interface ProductService {

	long addProduct(ProductRequest productRequest);

	List<Product> fetchProducts();

	ProductResponse getProductById(Integer id);

	void reduceQuantity(Integer id, Integer quantity);

}
