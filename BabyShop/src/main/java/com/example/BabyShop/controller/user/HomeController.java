package com.example.BabyShop.controller.user;

import com.example.BabyShop.service.CategoryService;
import com.example.BabyShop.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final ProductService productService;
    private final CategoryService categoryService;

    public HomeController(ProductService productService,
                          CategoryService categoryService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }

    // GET / → trang chủ người dùng
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("pageTitle", "Trang chủ");
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("newProducts", productService.getActiveProducts());
        return "index"; // → templates/index.html
    }
}