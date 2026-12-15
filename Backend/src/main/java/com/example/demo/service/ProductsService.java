package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import com.example.demo.entity.ProductsEntity;

public interface ProductsService {

	ProductsEntity saveProduct(ProductsEntity product);

	List<ProductsEntity> getAllProducts();

	Optional<ProductsEntity> getProductById(int productID);

	void deleteProducts(int productID);

	void deleteAllProducts();

	List<ProductsEntity> saveAllProducts(List<ProductsEntity> products);

	ProductsEntity updateProduct(int productID, ProductsEntity product);

}
