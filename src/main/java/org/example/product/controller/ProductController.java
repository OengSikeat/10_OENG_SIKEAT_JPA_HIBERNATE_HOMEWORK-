package org.example.product.controller;


import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.example.product.model.dto.Request.ProductRequest;
import org.example.product.model.dto.share.resource.ApiResponse;
import org.example.product.model.dto.share.resource.BaseResponse;
import org.example.product.model.dto.share.resource.PagedResponseListProduct;
import org.example.product.model.dto.share.resource.PaginationResponse;
import org.example.product.model.entity.Product;
import org.example.product.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/products")
@RequiredArgsConstructor
public class ProductController extends BaseResponse {

    private final ProductService productService;


    @GetMapping()
    public ResponseEntity<ApiResponse<PagedResponseListProduct>> getProducts(@RequestParam(defaultValue = "1") @Positive Integer page,
                                                                  @RequestParam(defaultValue = "10") @Positive Integer size) {
        List<Product> products = productService.getAllProducts(page,size);
        PaginationResponse paginationResponse = new PaginationResponse(page,size,productService.countAllProducts());
        PagedResponseListProduct pagedResponseListProduct = PagedResponseListProduct.builder()
                .items(products)
                .pagination(paginationResponse)
                .build();
        return responseEntity("get all products successfully", HttpStatus.OK,pagedResponseListProduct);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> getProductById(@PathVariable Integer id) {
        Product product = productService.getProductById(id);
        return responseEntity("get product "+id+" successfully", HttpStatus.OK,product);
    }

    @PostMapping()
    public ResponseEntity<ApiResponse<Product>> addProduct(@Valid @RequestBody ProductRequest request) {
        Product product = productService.createProduct(request);
        return responseEntity("Create Product Successfully",HttpStatus.CREATED,product);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> updateProduct(@PathVariable Integer id, @Valid @RequestBody ProductRequest request) {
        Product product = productService.updateProduct(id,request);
        return responseEntity("Update Product "+id+" Successfully",HttpStatus.OK,product);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> deleteProduct(@PathVariable Integer id) {
        return responseEntity("Delete Product "+id+" successfully",HttpStatus.OK,productService.deleteProductById(id));
    }

    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<Product>>> getProductsByName(@RequestParam String name) {
        List<Product> products = productService.getProductsByName(name);
        return responseEntity("Products matching name '"+name+"' fetched successfully",HttpStatus.OK,products);
    }

    @GetMapping("/low-stock")
    public ResponseEntity<ApiResponse<List<Product>>> getProductsByQuantity(@RequestParam Integer quantity) {
        List<Product> products = productService.getProductsByQuantity(quantity);
        return responseEntity("Products with quantity less than "+quantity+" fetched successfully",HttpStatus.OK,products);
    }
}
