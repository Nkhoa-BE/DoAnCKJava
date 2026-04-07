package com.example.BabyShop.controller.user;

import com.example.BabyShop.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class SearchController {

    private final ProductService productService;

    public SearchController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/search")
    public String search(@RequestParam(name = "q", required = false) String q, Model model) {
        String query = q == null ? "" : q;
        model.addAttribute("pageTitle", "Tìm kiếm");
        model.addAttribute("query", query);
        model.addAttribute("results", productService.searchByName(query));
        return "search";
    }
}
