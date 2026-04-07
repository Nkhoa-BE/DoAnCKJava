package com.example.BabyShop.controller.user;

import com.example.BabyShop.entity.CartItem;
import com.example.BabyShop.service.CartService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    // GET /cart → xem giỏ hàng
    @GetMapping
    public String view(HttpSession session, Model model) {
        List<CartItem> items = cartService.getCart(session);
        BigDecimal total = cartService.totalPrice(session);
        model.addAttribute("pageTitle", "Giỏ hàng");
        model.addAttribute("cartItems", items);
        model.addAttribute("subtotal", total);
        return "cart";
    }

    // POST /cart/add → thêm sản phẩm vào giỏ
    @PostMapping("/add")
    public String add(@RequestParam Long productId,
                      @RequestParam(required = false) String size,
                      @RequestParam(defaultValue = "1") int quantity,
                      HttpSession session,
                      RedirectAttributes redirectAttributes) {
        if (size == null || size.isBlank()) {
            redirectAttributes.addFlashAttribute("cartError", "Vui lòng chọn size!");
            return "redirect:/product/" + productId;
        }
        cartService.addToCart(session, productId, size, Math.max(1, quantity));
        redirectAttributes.addFlashAttribute("cartMessage", "Đã thêm vào giỏ hàng!");
        return "redirect:/cart";
    }

    // POST /cart/update → cập nhật số lượng theo index
    @PostMapping("/update")
    public String update(@RequestParam int index,
                         @RequestParam int quantity,
                         HttpSession session) {
        cartService.updateQuantity(session, index, quantity);
        return "redirect:/cart";
    }

    // POST /cart/remove → xóa sản phẩm theo index
    @PostMapping("/remove")
    public String remove(@RequestParam int index,
                         HttpSession session) {
        cartService.removeFromCart(session, index);
        return "redirect:/cart";
    }

    // POST /cart/clear → xóa toàn bộ giỏ hàng
    @PostMapping("/clear")
    public String clear(HttpSession session) {
        cartService.clearCart(session);
        return "redirect:/cart";
    }
}