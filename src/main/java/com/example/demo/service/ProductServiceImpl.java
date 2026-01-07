package com.example.demo.service;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductResponse;
import com.example.demo.entity.Product;
import com.example.demo.exception.ProductServiceCustomException;
import com.example.demo.repository.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
	private ProductRepository repository;
	
	@Override
	public long addProduct(ProductRequest productRequest) {
	 	Product product = new Product();
		BeanUtils.copyProperties(productRequest, product);
		product = repository.save(product);
		return product.getId();
	}

	@Override
	public List<Product> fetchProducts() {
		return repository.findAll();
	}

	@Override
	public ProductResponse getProductById(Integer id) {
		Product product = repository.findById(id).orElseThrow(
				() -> new ProductServiceCustomException("product not found with given id " + id, "PRODUCT_NOT_FOUND"));
		ProductResponse resp = new ProductResponse();
		BeanUtils.copyProperties(product, resp);
		resp.setProductId(product.getId());
		return resp;
	}

	@Override
	public void reduceQuantity(Integer id, Integer quantity) {
		Product product = repository.findById(id).orElseThrow(()-> new ProductServiceCustomException("product not found with given id "+id,"PRODUCT_NOT_FOUND"));
		if(product.getQuantity() < quantity) {
			throw new ProductServiceCustomException("product does not have sufficient quantity"+id,"INSUFFICIENT_QUANTITY");
		}
		product.setQuantity(product.getQuantity() - quantity);
		repository.save(product);
	}

}
