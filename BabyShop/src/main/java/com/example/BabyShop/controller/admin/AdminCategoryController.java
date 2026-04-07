package com.example.BabyShop.controller.admin;

import com.example.BabyShop.entity.Category;
import com.example.BabyShop.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
// Tất cả URL trong class này đều bắt đầu bằng /admin/categories
@RequestMapping("/admin/categories")
@RequiredArgsConstructor
public class AdminCategoryController {

    private final CategoryService categoryService;

    // GET /admin/categories → hiển thị danh sách
    @GetMapping
    public String list(Model model) {
        // Model là "túi dữ liệu" truyền từ Controller sang HTML
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/categories/list"; // → templates/admin/categories/list.html
    }

    // GET /admin/categories/new → hiển thị form thêm mới
    @GetMapping("/new")
    public String showCreateForm(Model model) {
        // Truyền object rỗng vào form để Thymeleaf bind dữ liệu
        model.addAttribute("category", new Category());
        model.addAttribute("pageTitle", "Thêm danh mục mới");
        return "admin/categories/form";
    }

    // GET /admin/categories/edit/{id} → hiển thị form sửa
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        // @PathVariable: lấy {id} từ URL
        model.addAttribute("category", categoryService.getCategoryById(id));
        model.addAttribute("pageTitle", "Chỉnh sửa danh mục");
        return "admin/categories/form"; // Dùng chung 1 form cho cả thêm và sửa
    }

    // POST /admin/categories/save → lưu dữ liệu từ form
    @PostMapping("/save")
    public String save(@ModelAttribute Category category,
                       RedirectAttributes redirectAttributes) {
        // @ModelAttribute: Spring tự lấy dữ liệu từ form HTML và nhét vào object Category
        try {
            if (category.getId() == null) {
                categoryService.saveCategory(category);
                redirectAttributes.addFlashAttribute("successMessage", "Thêm danh mục thành công!");
            } else {
                categoryService.updateCategory(category.getId(), category);
                redirectAttributes.addFlashAttribute("successMessage", "Cập nhật thành công!");
            }
        } catch (RuntimeException e) {
            // Nếu lỗi (ví dụ tên trùng) → báo lỗi cho người dùng
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        // redirect: chuyển hướng về trang danh sách sau khi lưu
        return "redirect:/admin/categories";
    }

    // GET /admin/categories/delete/{id} → xóa danh mục
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id,
                         RedirectAttributes redirectAttributes) {
        try {
            categoryService.deleteCategory(id);
            redirectAttributes.addFlashAttribute("successMessage", "Xóa danh mục thành công!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/admin/categories";
    }
}
