package org.example.product.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.product.exception.NotFoundException;
import org.example.product.model.dto.Request.ProductRequest;
import org.example.product.model.dto.share.resource.BaseResponse;
import org.example.product.model.entity.Product;
import org.example.product.repository.ProductRepository;
import org.example.product.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl extends BaseResponse implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public List<Product> getAllProducts(Integer page, Integer size) {
        return productRepository.getAllProduct(page,size);
    }

    @Override
    public int countAllProducts() {
        return productRepository.countAllProducts();
    }

    @Override
    public Product createProduct(ProductRequest request) {
        return productRepository.createProduct(request);
    }

    @Override
    public Product getProductById(Integer id) {
        Product product = productRepository.getProductById(id);
        if (product == null) {
           throw new NotFoundException("Product "+id+" not found");
        }
        return product;
    }

    @Override
    public Product updateProduct(Integer id, ProductRequest request) {
        Product product = productRepository.getProductById(id);
        if (product == null) {
            throw new NotFoundException("Product "+id+" not found");
        }
        return productRepository.updateProduct(id,request);
    }

    @Override
    public Product deleteProductById(Integer id) {
        Product product = productRepository.getProductById(id);
        if (product == null) {
            throw new NotFoundException("Product "+id+" not found");
        }
        return productRepository.deleteProductById(id);
    }

    @Override
    public List<Product> getProductsByName(String name) {
        return productRepository.getProductByName(name);
    }

    @Override
    public List<Product> getProductsByQuantity(Integer quantity) {
        return productRepository.getProductsByQuantity(quantity);
    }
}
