package com.example.BabyShop.controller.user;

import com.example.BabyShop.entity.CartItem;
import com.example.BabyShop.entity.Order;
import com.example.BabyShop.entity.OrderItem;
import com.example.BabyShop.entity.User;
import com.example.BabyShop.repository.UserRepository;
import com.example.BabyShop.service.CartService;
import com.example.BabyShop.service.OrderService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;
    private final CartService cartService;
    private final UserRepository userRepository;

    // GET /order/checkout → trang nhập thông tin đặt hàng
    @GetMapping("/checkout")
    public String checkout(HttpSession session, Model model,
                           @AuthenticationPrincipal UserDetails userDetails) {
        List<CartItem> items = cartService.getCart(session);
        if (items == null || items.isEmpty()) {
            return "redirect:/cart";
        }
        // Lấy thông tin user để điền sẵn vào form
        User user = userRepository.findByEmail(userDetails.getUsername()).orElse(null);
        model.addAttribute("cartItems", items);
        model.addAttribute("subtotal", cartService.totalPrice(session));
        model.addAttribute("user", user);
        return "checkout";
    }

    // POST /order/place → xử lý đặt hàng
    @PostMapping("/place")
    public String placeOrder(@RequestParam String shippingAddress,
                             @RequestParam String paymentMethod,
                             @RequestParam(required = false) String couponCode,
                             HttpSession session,
                             @AuthenticationPrincipal UserDetails userDetails,
                             RedirectAttributes redirectAttributes) {
        List<CartItem> items = cartService.getCart(session);
        if (items == null || items.isEmpty()) {
            return "redirect:/cart";
        }

        try {
            User user = userRepository.findByEmail(userDetails.getUsername()).orElse(null);

            // Tạo order
            Order order = new Order();
            order.setUser(user);
            order.setShippingAddress(shippingAddress);
            order.setPaymentMethod(paymentMethod);

            // Chuyển CartItem → OrderItem
            List<OrderItem> orderItems = new ArrayList<>();
            for (CartItem cartItem : items) {
                OrderItem oi = new OrderItem();
                oi.setProduct(cartItem.getProduct());
                oi.setQuantity(cartItem.getQuantity());
                oi.setUnitPrice(cartItem.getUnitPrice());
                oi.setOrder(order);
                orderItems.add(oi);
            }
            order.setOrderItems(orderItems);

            // Lưu đơn hàng
            Order saved = orderService.createOrder(order, couponCode);

            // Xóa giỏ hàng sau khi đặt thành công
            cartService.clearCart(session);

            redirectAttributes.addFlashAttribute("orderId", saved.getId());
            redirectAttributes.addFlashAttribute("totalAmount", saved.getTotalAmount());
            return "redirect:/order/success";

        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
            return "redirect:/order/checkout";
        }
    }

    // GET /order/success → trang đặt hàng thành công
    @GetMapping("/success")
    public String success(Model model) {
        return "order-success";
    }
}