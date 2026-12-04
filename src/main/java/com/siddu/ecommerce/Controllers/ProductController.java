package com.siddu.ecommerce.Controllers;

import com.siddu.ecommerce.Entity.Product;
import com.siddu.ecommerce.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping
public class ProductController {
    private final ProductService productService;
    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;

    }

    @GetMapping("/api/simulate/check")
    public String check(){
        return "check";
    }
    @GetMapping("/api/simulate/null-pointer")
    public String simulateNullPointer(){
        productService.simulateNullPointer();
        return "simulateNullPointer";
    }

    @GetMapping("/api/simulate/database-error")
    public void simulateDatabaseError() {
        productService.simulateDatabaseError();
    }

    @GetMapping("/api/products/search")
    public List<Product> searchProducts(@RequestParam(required = false) String name) {
        return productService.searchProductsByName(name);
    }
}
