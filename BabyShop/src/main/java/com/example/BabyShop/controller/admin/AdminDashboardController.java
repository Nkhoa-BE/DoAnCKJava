package com.example.BabyShop.controller.admin;

import com.example.BabyShop.entity.Order.OrderStatus;
import com.example.BabyShop.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminDashboardController {

    private final OrderService orderService;
    private final ProductService productService;
    private final UserService userService;
    private final CategoryService categoryService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        // ===== SỐ LIỆU TỔNG QUAN =====
        model.addAttribute("totalProducts",  productService.getAllProducts().size());
        model.addAttribute("totalUsers",     userService.getAllUsers().size());
        model.addAttribute("totalCategories",categoryService.getAllCategories().size());

        // Đếm đơn theo từng trạng thái
        model.addAttribute("totalPending",    orderService.countByStatus(OrderStatus.PENDING));
        model.addAttribute("totalProcessing", orderService.countByStatus(OrderStatus.PROCESSING));
        model.addAttribute("totalShipping",   orderService.countByStatus(OrderStatus.SHIPPING));
        model.addAttribute("totalCompleted",  orderService.countByStatus(OrderStatus.COMPLETED));
        model.addAttribute("totalCancelled",  orderService.countByStatus(OrderStatus.CANCELLED));

        // ===== DOANH THU =====
        LocalDateTime now = LocalDateTime.now();

        // Doanh thu hôm nay
        model.addAttribute("revenueToday", orderService.getRevenue(
                now.toLocalDate().atStartOfDay(),
                now
        ));

        // Doanh thu tháng này
        model.addAttribute("revenueThisMonth", orderService.getRevenue(
                now.withDayOfMonth(1).toLocalDate().atStartOfDay(),
                now
        ));

        // Doanh thu năm nay
        model.addAttribute("revenueThisYear", orderService.getRevenue(
                now.withDayOfYear(1).toLocalDate().atStartOfDay(),
                now
        ));

        // ===== DỮ LIỆU BIỂU ĐỒ (7 ngày gần nhất) =====
        // Tạo mảng nhãn ngày và doanh thu tương ứng
        StringBuilder labels  = new StringBuilder();
        StringBuilder revenues = new StringBuilder();

        for (int i = 6; i >= 0; i--) {
            LocalDateTime start = now.minusDays(i).toLocalDate().atStartOfDay();
            LocalDateTime end   = now.minusDays(i).toLocalDate().atTime(23, 59, 59);

            String dayLabel = start.toLocalDate()
                    .format(java.time.format.DateTimeFormatter.ofPattern("dd/MM"));

            java.math.BigDecimal rev = orderService.getRevenue(start, end);

            labels.append("'").append(dayLabel).append("'");
            revenues.append(rev.toPlainString());

            if (i > 0) {
                labels.append(",");
                revenues.append(",");
            }
        }

        model.addAttribute("chartLabels",   labels.toString());
        model.addAttribute("chartRevenues", revenues.toString());

        // ===== 5 ĐƠN HÀNG MỚI NHẤT =====
        model.addAttribute("recentOrders",
                orderService.getAllOrders().stream()
                        .sorted((a, b) -> b.getCreatedAt().compareTo(a.getCreatedAt()))
                        .limit(5)
                        .toList()
        );

        return "admin/dashboard";
    }
}