package org.example.product.service;

import org.example.product.model.dto.Request.ProductRequest;
import org.example.product.model.entity.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts(Integer page,Integer size);

    int countAllProducts();

    Product createProduct(ProductRequest request);

    Product getProductById(Integer id);

    Product updateProduct(Integer id, ProductRequest request);

    Product deleteProductById(Integer id);

    List<Product> getProductsByName(String name);

    List<Product> getProductsByQuantity(Integer quantity);
}
