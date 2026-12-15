package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.ProductsEntity;
import com.example.demo.repository.ProductsRepository;

@Service
public class ProductsServiceImp implements ProductsService {
	@Autowired
	private ProductsRepository product_repository;

	@Override
	public ProductsEntity saveProduct(ProductsEntity product) {
		return product_repository.save(product);
	}

	@Override
	public List<ProductsEntity> getAllProducts() {
		return product_repository.findAll();
	}

	@Override
	public Optional<ProductsEntity> getProductById(int productID) {
		return product_repository.findById(productID);
	}

	@Override
	public void deleteProducts(int productID) {

		product_repository.deleteById(productID);
	}

	@Override
	public void deleteAllProducts() {
		product_repository.deleteAll();
	}

	@Override
	public List<ProductsEntity> saveAllProducts(List<ProductsEntity> products) {
		return product_repository.saveAll(products);
	}

	@Override
	public ProductsEntity updateProduct(int productID, ProductsEntity product) {

		ProductsEntity data = product_repository.findById(productID).orElse(null);

		if (data != null) {
			data.setProductName(product.getProductName());
			data.setProductPrice(product.getProductPrice());
		}
		return product_repository.save(data);

	}
}
