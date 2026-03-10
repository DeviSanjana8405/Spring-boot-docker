package com.examplewsb.WebSQLApp.controller;

import com.examplewsb.WebSQLApp.model.Product;
import com.examplewsb.WebSQLApp.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/")
public class HomeController {

    @Autowired
    private ProductService productService;

    @GetMapping("")
    public List<Product> products() {
        return productService.getProducts();
    }
}
