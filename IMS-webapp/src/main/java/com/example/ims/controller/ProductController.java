package com.example.ims.controller;

import com.example.ims.model.Product;
import com.example.ims.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ProductController {

    @Autowired
    private ProductService service;

    // Home page displaying all products
    @RequestMapping("/")
    public String home(Model model) {
        model.addAttribute("products", service.getAllProducts());
        return "allProductDetails"; // maps to /jsp/allProductDetails.jsp
    }

    // Show form to add product
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product());
        return "addProduct"; // maps to /jsp/addProduct.jsp
    }

    // Process form and add product
    @PostMapping("/addProduct")
    public String add(@ModelAttribute Product product) {
        service.addProduct(product);
        return "redirect:/";
    }

    // Show form to edit product
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable int id, Model model) {
        model.addAttribute("product", service.getProduct(id));
        return "editProductDetails"; // maps to /jsp/editProductDetails.jsp
    }

    // Process edited product
    @PostMapping("/updateProduct")
    public String update(@ModelAttribute Product product) {
        service.updateProduct(product);
        return "redirect:/";
    }

    // Delete product
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable int id) {
        service.deleteProduct(id);
        return "redirect:/";
    }

    // View product detail
    @GetMapping("/view/{id}")
    public String view(@PathVariable int id, Model model) {
        model.addAttribute("product", service.getProduct(id));
        return "productInfoDisplay"; // maps to /jsp/productInfoDisplay.jsp
    }
}
