package com.siddu.ecommerce.service;

import com.siddu.ecommerce.Entity.Product;
import com.siddu.ecommerce.repository.Productrepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductService.class);

    private final Productrepository productrepository;
    @Autowired
    public ProductService(Productrepository productrepository) {
        this.productrepository = productrepository;
    }

    public List<Product> searchProductsByName(String name) {
        String searchName = name.trim();
        log.info("Searching products by name: {}", searchName);
        return productrepository.findByNameContainingIgnoreCase(searchName);
    }

    public void simulateNullPointer() {
        String productName = null;

        // Deliberately trigger NullPointerException
        productName.length();
    }

    public void simulateDatabaseError() {
        productrepository.simulateDatabaseError();
    }
}
