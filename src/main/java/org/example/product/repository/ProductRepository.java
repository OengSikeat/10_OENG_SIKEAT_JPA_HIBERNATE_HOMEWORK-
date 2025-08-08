package org.example.product.repository;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.product.model.dto.Request.ProductRequest;
import org.example.product.model.entity.Product;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
@Transactional
public class ProductRepository {

    @PersistenceContext
    EntityManager em;

    public List<Product> getAllProduct(Integer page,Integer size) {
        List<Product> products = em.createQuery("SELECT p from Product p")
                .setFirstResult((page-1)*size)
                .setMaxResults(size)
                .getResultList();
        return products;
    }

    public int countAllProducts() {
        Long count =(Long) em.createQuery("SELECT COUNT(p.id) from Product p").getSingleResult();
        return  count.intValue();
    }

    public Product createProduct(ProductRequest request) {
        Product product = Product.builder()
                .name(request.getName())
                .price(request.getPrice())
                .quantity(request.getQuantity())
                .build();
        em.persist(product);
        return product;
    }

    public Product getProductById(Integer id) {
        Product product = em.find(Product.class, id);
        return product;
    }

    public Product updateProduct(Integer id, ProductRequest request) {
        Product product = em.find(Product.class, id);
        em.detach(product);
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setQuantity(request.getQuantity());
        em.merge(product);
        return product;
    }

    public Product deleteProductById(Integer id) {
        em.remove(em.find(Product.class, id));
        return null;
    }

    public List<Product> getProductByName(String name) {
        List<Product> products =em.createQuery("SELECT p from Product p WHERE p.name ILIKE :name").setParameter("name", "%"+name.trim()+"%").getResultList();
        return products;
    }

    public List<Product> getProductsByQuantity(Integer quantity) {
        List<Product> products = em.createQuery("SELECT p from Product p WHERE p.quantity<:quantity").setParameter("quantity", quantity).getResultList();
        return products;
    }
}
