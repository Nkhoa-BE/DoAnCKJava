package com.example.BabyShop.controller.admin;

import com.example.BabyShop.entity.Coupon;
import com.example.BabyShop.service.CouponService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/coupons")
@RequiredArgsConstructor
public class AdminCouponController {

    private final CouponService couponService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("coupons", couponService.getAllCoupons());
        return "admin/coupons/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("coupon", new Coupon());
        model.addAttribute("pageTitle", "Thêm mã giảm giá");
        return "admin/coupons/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        model.addAttribute("coupon", couponService.getCouponById(id));
        model.addAttribute("pageTitle", "Chỉnh sửa mã giảm giá");
        return "admin/coupons/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Coupon coupon,
                       RedirectAttributes redirectAttributes) {
        try {
            couponService.saveCoupon(coupon);
            redirectAttributes.addFlashAttribute("successMessage",
                    coupon.getId() == null ? "Thêm mã giảm giá thành công!" : "Cập nhật thành công!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/admin/coupons";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            couponService.deleteCoupon(id);
            redirectAttributes.addFlashAttribute("successMessage", "Xóa mã giảm giá thành công!");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
        }
        return "redirect:/admin/coupons";
    }

    // Bật/tắt mã giảm giá
    @GetMapping("/toggle/{id}")
    public String toggle(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        Coupon coupon = couponService.getCouponById(id);
        coupon.setActive(!coupon.getActive());
        couponService.saveCoupon(coupon);
        redirectAttributes.addFlashAttribute("successMessage", "Cập nhật trạng thái thành công!");
        return "redirect:/admin/coupons";
    }
}