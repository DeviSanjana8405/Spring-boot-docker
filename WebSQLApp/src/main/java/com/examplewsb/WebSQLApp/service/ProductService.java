package com.examplewsb.WebSQLApp.service;

import com.examplewsb.WebSQLApp.model.AuditLog;
import com.examplewsb.WebSQLApp.model.Product;
import com.examplewsb.WebSQLApp.repository.AuditLogRepository;
import com.examplewsb.WebSQLApp.repository.ProductRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private AuditLogRepository auditLogRepository;


    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(int prodId) {
        return productRepository.findById(prodId).orElse(null);
    }

    public void addProduct(Product prod) {
        if (productRepository.existsByProdName(prod.getProdName())) {
            throw new IllegalArgumentException("Product already exists");
        }
        productRepository.save(prod);
        logAction("ADD", "Added product: " + prod.getProdName());
    }

    public void updateProduct(Product prod) {
        if (!productRepository.existsById(prod.getProdId())) {
            throw new IllegalArgumentException("Product not found");
        }
        productRepository.save(prod);
    }


    public boolean deleteProduct(int prodId) {
        if (!productRepository.existsById(prodId)) {
            return false;
            //throw new IllegalArgumentException("Product with ID " + prodId + " does not exist");
        }
        productRepository.deleteById(prodId);
        logAction("DELETE", "Deleted product ID: " + prodId);
        return true;
    }


//    public int getNextAvailableId() {
//        return productRepository.findAll().stream()
//                .mapToInt(Product::getProdId)
//                .max()
//                .orElse(0) + 1;
//    }
//
//    public void shiftProductIdsAfterDeletion(int deletedId) {
//        List<Product> products = productRepository.findAll().stream()
//                .filter(p -> p.getProdId() > deletedId)
//                .sorted(Comparator.comparingInt(Product::getProdId))
//                .collect(Collectors.toList());
//
//        for (Product p : products) {
//            p.setProdId(p.getProdId() - 1);
//            productRepository.save(p);
//        }
//    }

    public List<Product> searchProducts(String keyword) {
        return productRepository.searchByName(keyword);
    }

    public List<Product> filterProductsByPrice(double min, double max) {
        return productRepository.filterByPriceRange(min, max);
    }

    public List<Product> getAllSorted(String sortBy, boolean asc) {
        List<Product> products = productRepository.findAll();
        Comparator<Product> comparator;

        if ("name".equalsIgnoreCase(sortBy)) {
            comparator = Comparator.comparing(Product::getProdName);
        } else {
            comparator = Comparator.comparingInt(Product::getProdId);
        }

        if (!asc) {
            comparator = comparator.reversed();
        }

        return products.stream().sorted(comparator).collect(Collectors.toList());
    }


    public List<Product> searchByName(String keyword) {
        return productRepository.searchByName(keyword);
    }

    private void logAction(String action, String details) {
        AuditLog log = new AuditLog();
        log.setAction(action);
        log.setDetails(details);
        log.setTimestamp(LocalDateTime.now());
        auditLogRepository.save(log);
    }

    public List<AuditLog> getAuditLogs() {
        return auditLogRepository.findAll();
    }
}
