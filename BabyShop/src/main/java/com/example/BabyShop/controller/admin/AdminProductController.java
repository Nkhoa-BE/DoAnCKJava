package com.example.BabyShop.controller.admin;

import com.example.BabyShop.entity.Product;
import com.example.BabyShop.service.CategoryService;
import com.example.BabyShop.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.io.IOException;
import java.nio.file.*;

@Controller
@RequestMapping("/admin/products")
@RequiredArgsConstructor
public class AdminProductController {

    private final ProductService productService;
    private final CategoryService categoryService;

    // Thư mục lưu ảnh upload — nằm trong static/images/products/
    private static final String UPLOAD_DIR = "src/main/resources/static/images/products/";

    // GET /admin/products → danh sách sản phẩm
    @GetMapping
    public String list(Model model,
                       @RequestParam(required = false) String keyword,
                       @RequestParam(required = false) Long categoryId) {
        // Tìm kiếm nếu có keyword, không thì lấy tất cả
        if (keyword != null && !keyword.isBlank()) {
            model.addAttribute("products", productService.searchByName(keyword));
            model.addAttribute("keyword", keyword);
        } else if (categoryId != null) {
            model.addAttribute("products", productService.getProductsByCategory(categoryId));
            model.addAttribute("categoryId", categoryId);
        } else {
            model.addAttribute("products", productService.getAllProducts());
        }
        // Truyền danh sách category để hiển thị bộ lọc
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/products/list";
    }

    // GET /admin/products/new → form thêm mới
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("pageTitle", "Thêm sản phẩm mới");
        return "admin/products/form";
    }

    // GET /admin/products/edit/{id} → form sửa
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("product", productService.getProductById(id));
        model.addAttribute("categories", categoryService.getAllCategories());
        model.addAttribute("pageTitle", "Chỉnh sửa sản phẩm");
        return "admin/products/form";
    }

    // POST /admin/products/save → lưu sản phẩm + xử lý upload ảnh
    @PostMapping("/save")
    public String save(@ModelAttribute Product product,
                       // imageFile: file ảnh từ form upload
                       @RequestParam("imageFile") MultipartFile imageFile,
                       RedirectAttributes redirectAttributes) {
        try {
            // Xử lý upload ảnh nếu có chọn file
            if (!imageFile.isEmpty()) {
                // Tạo thư mục nếu chưa tồn tại
                Path uploadPath = Paths.get(UPLOAD_DIR);
                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }
                // Lấy tên file gốc và lưu vào thư mục
                String filename = imageFile.getOriginalFilename();
                Path filePath = uploadPath.resolve(filename);
                Files.copy(imageFile.getInputStream(), filePath,
                        StandardCopyOption.REPLACE_EXISTING);
                // Lưu đường dẫn tương đối vào DB
                // /images/products/ten-file.jpg
                product.setImageUrl("/images/products/" + filename);
            }

            if (product.getId() == null) {
                productService.saveProduct(product);
                redirectAttributes.addFlashAttribute("successMessage",
                        "Thêm sản phẩm thành công!");
            } else {
                productService.updateProduct(product.getId(), product);
                redirectAttributes.addFlashAttribute("successMessage",
                        "Cập nhật sản phẩm thành công!");
            }
        } catch (IOException e) {
            redirectAttributes.addFlashAttribute("errorMessage",
                    "Lỗi upload ảnh: " + e.getMessage());
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/admin/products";
    }

    // GET /admin/products/delete/{id} → xóa mềm sản phẩm
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            productService.softDeleteProduct(id);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Đã ẩn sản phẩm thành công!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/admin/products";
    }
}