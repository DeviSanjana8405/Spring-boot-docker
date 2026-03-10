package com.examplewsb.WebSQLApp.controller;

import com.examplewsb.WebSQLApp.model.AuditLog;
import com.examplewsb.WebSQLApp.model.Product;
import com.examplewsb.WebSQLApp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductService service;

    @Autowired
    public ProductController(ProductService service) {
        this.service = service;
    }
    @GetMapping("/")
    public List<Product> getProduct() {
        return service.getProducts();
    }

    @GetMapping("/{prodId}")
    public Product getProductById(@PathVariable int prodId) {
        return service.getProductById(prodId);
    }

    @GetMapping("/search-by-name")
    public ResponseEntity<List<Product>> searchByName(@RequestParam String keyword) {
        return ResponseEntity.ok(service.searchProducts(keyword));
    }

    @GetMapping("/filter")
    public ResponseEntity<List<Product>> filterByPrice(@RequestParam double min, @RequestParam double max) {
        return ResponseEntity.ok(service.filterProductsByPrice(min, max));
    }

    @GetMapping("/sort")
    public List<Product> sort(@RequestParam String sortBy, @RequestParam(defaultValue = "true") boolean asc) {
        return service.getAllSorted(sortBy, asc);
    }


    @PostMapping("/")
    public ResponseEntity<?> addProduct(@Valid @RequestBody Product prod, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body("Invalid product data");
        }

        try {
            service.addProduct(prod);
            return ResponseEntity.ok("Product added successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @PutMapping("/")
    public ResponseEntity<String> updateProduct(@Valid @RequestBody Product prod, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body("Invalid product data");
        }

        try {
            service.updateProduct(prod);
            return ResponseEntity.ok("Product updated successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{prodId}")
    public ResponseEntity<String> deleteProduct(@PathVariable int prodId) {
        if (service.deleteProduct(prodId)) {
            return ResponseEntity.ok("Product deleted successfully");
        } else  {
            return new ResponseEntity<>("No Product Found", HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/audit-logs")
    public List<AuditLog> getAuditLogs() {
        return service.getAuditLogs();
    }
}
