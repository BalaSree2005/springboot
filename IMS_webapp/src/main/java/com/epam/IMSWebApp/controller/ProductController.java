// ProductController.java
package com.epam.IMSWebApp.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.bind.annotation.RequestParam;

import com.epam.IMSWebApp.model.Product;
import com.epam.IMSWebApp.service.ProductService;

@Controller
public class ProductController {
    
    @Autowired
    ProductService service;

    // Show Add Product Form (GET)
    @GetMapping("/addProduct")
    public ModelAndView showAddProductForm() {
        ModelAndView mv = new ModelAndView("addproduct");
        mv.addObject("product", new Product());
        return mv;
    }

    // Handle Product Submission (POST)
    @PostMapping("/addProduct")
    public ModelAndView saveProduct(Product product) {
        service.addProduct(product);
        return new ModelAndView("redirect:/allproducts");
    }

    @GetMapping("/allproducts")
    public ModelAndView allproducts() {
        List<Product> list = service.getAll();
        ModelAndView mv = new ModelAndView("allproducts");
        mv.addObject("products", list);
        return mv;
    }

    @GetMapping("/editProduct")
    public ModelAndView editProduct(@RequestParam int id) {
        Product p = service.getProduct(id);
        ModelAndView mv = new ModelAndView("editproduct");
        mv.addObject("product", p);
        return mv;
    }

    @PostMapping("/updateProduct")
    public ModelAndView updateProduct(Product product) {
        service.update(product);
        return new ModelAndView("redirect:/allproducts");
    }

    @GetMapping("/deleteProduct")
    public ModelAndView deleteProduct(@RequestParam int id) {
        service.delete(id);
        return new ModelAndView("redirect:/allproducts");
    }

    @GetMapping("/view")
    public String view() {
        return "view";
    }
}
