package com.tka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.tka.model.Product;
import com.tka.service.ProductService;

@Controller
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/get-Allproduct")
    public String getAllProduct(Model model) {

        List<Product> product = productService.getAllProduct();
        model.addAttribute("product", product);

        return "allproductsDetails";
    }

}     