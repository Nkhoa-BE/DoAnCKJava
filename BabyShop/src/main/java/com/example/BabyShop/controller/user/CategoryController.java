package com.example.BabyShop.controller.user;

import com.example.BabyShop.entity.Category;
import com.example.BabyShop.entity.Product;
import com.example.BabyShop.service.CategoryService;
import com.example.BabyShop.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/category")
public class CategoryController {

    private final ProductService productService;
    private final CategoryService categoryService;

    public CategoryController(ProductService productService,
                              CategoryService categoryService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }

    // GET /category/{id} → danh sách sản phẩm theo danh mục
    @GetMapping("/{id}")
    public String category(@PathVariable Long id, Model model) {
        Category category = categoryService.getCategoryById(id);
        List<Product> products = productService.getProductsByCategory(id);

        model.addAttribute("pageTitle", category.getName());
        model.addAttribute("currentCategory", category);
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("products", products);
        return "category";
    }

    // GET /category → tất cả danh mục
    @GetMapping
    public String allCategories(Model model) {
        model.addAttribute("pageTitle", "Tất cả danh mục");
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("products", productService.getActiveProducts());
        return "category";
    }
}