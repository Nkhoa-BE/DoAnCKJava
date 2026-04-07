package com.example.BabyShop.controller.admin;

import com.example.BabyShop.entity.Order.OrderStatus;
import com.example.BabyShop.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/orders")
@RequiredArgsConstructor
public class AdminOrderController {

    private final OrderService orderService;

    // Danh sách đơn hàng, có thể lọc theo trạng thái
    @GetMapping
    public String list(Model model,
                       @RequestParam(required = false) String status) {
        if (status != null && !status.isBlank()) {
            OrderStatus orderStatus = OrderStatus.valueOf(status);
            model.addAttribute("orders", orderService.getOrdersByStatus(orderStatus));
            model.addAttribute("selectedStatus", status);
        } else {
            model.addAttribute("orders", orderService.getAllOrders());
        }
        // Truyền tất cả trạng thái để hiển thị bộ lọc
        model.addAttribute("statuses", OrderStatus.values());
        return "admin/orders/list";
    }

    // Xem chi tiết đơn hàng
    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("order", orderService.getOrderById(id));
        model.addAttribute("statuses", OrderStatus.values());
        return "admin/orders/detail";
    }

    // Cập nhật trạng thái đơn hàng
    @PostMapping("/{id}/status")
    public String updateStatus(@PathVariable Long id,
                               @RequestParam String status,
                               RedirectAttributes redirectAttributes) {
        try {
            OrderStatus newStatus = OrderStatus.valueOf(status);
            orderService.updateOrderStatus(id, newStatus);
            redirectAttributes.addFlashAttribute("successMessage",
                    "Cập nhật trạng thái đơn hàng #" + id + " thành công!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/admin/orders/" + id;
    }
}