package com.example.BabyShop.controller.user;

import com.example.BabyShop.entity.Product;
import com.example.BabyShop.service.CategoryService;
import com.example.BabyShop.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/product")
public class ProductController {

    private final ProductService productService;
    private final CategoryService categoryService;

    public ProductController(ProductService productService,
                             CategoryService categoryService) {
        this.productService = productService;
        this.categoryService = categoryService;
    }

    // GET /product/{id} → xem chi tiết sản phẩm
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Product product = productService.getProductById(id);

        // Lấy sản phẩm liên quan (cùng danh mục, tối đa 4 sản phẩm)
        List<Product> related = productService
                .getProductsByCategory(product.getCategory().getId())
                .stream()
                .filter(p -> !p.getId().equals(id)) // bỏ sản phẩm hiện tại
                .limit(4)
                .toList();

        model.addAttribute("pageTitle", product.getName());
        model.addAttribute("product", product);
        model.addAttribute("related", related);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "product-detail";
    }
}