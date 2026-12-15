package com.example.demo.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.ProductsEntity;
import com.example.demo.service.ProductsService;

@RestController
public class ProductsController {

	@Autowired
	private ProductsService product_service;

	@PostMapping("/add")
	public ProductsEntity addProduct(@RequestBody ProductsEntity product) {
		return product_service.saveProduct(product);
	}

	@PostMapping("/addAll")
	public List<ProductsEntity> addProducts(@RequestBody List<ProductsEntity> products) {
		return product_service.saveAllProducts(products);
	}

	@GetMapping("/view")
	public List<ProductsEntity> viewProducts() {
		return product_service.getAllProducts();
	}

	@GetMapping("/view/{productID}")
	public Optional<ProductsEntity> viewProductsproductID(@PathVariable int productID) {
		return product_service.getProductById(productID);
	}

	@DeleteMapping("/deleteId/{productID}")
	public void deleteProducts(@PathVariable int productID) {
		product_service.deleteProducts(productID);
	}

	@DeleteMapping("/deleteAll")
	public void deleteAllProducts() {
		product_service.deleteAllProducts();
	}

	@PutMapping("/update/{productID}")
	public ProductsEntity updateProduct(@PathVariable int productID, @RequestBody ProductsEntity product) {
		return product_service.updateProduct(productID, product);
	}

}
