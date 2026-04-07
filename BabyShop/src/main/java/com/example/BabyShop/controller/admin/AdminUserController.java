package com.example.BabyShop.controller.admin;

import com.example.BabyShop.entity.User;
import com.example.BabyShop.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/users")
@RequiredArgsConstructor
public class AdminUserController {

    private final UserService userService;

    // Danh sách người dùng
    @GetMapping
    public String list(Model model) {
        model.addAttribute("users", userService.getAllUsers());
        return "admin/users/list";
    }

    // Xem chi tiết + lịch sử đơn hàng
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        User user = userService.getUserById(id);
        model.addAttribute("user", user);
        // orders được load tự động qua @OneToMany trong entity User
        return "admin/users/detail";
    }

    // Khóa / Mở tài khoản
    @GetMapping("/toggle/{id}")
    public String toggle(@PathVariable Long id,
                         RedirectAttributes redirectAttributes) {
        try {
            userService.toggleUserStatus(id);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Cập nhật trạng thái tài khoản thành công!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/admin/users";
    }
}