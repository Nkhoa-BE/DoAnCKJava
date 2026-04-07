package com.example.BabyShop.service;

import com.example.BabyShop.entity.Cart;
import com.example.BabyShop.entity.CartItem;
import com.example.BabyShop.entity.Product;
import com.example.BabyShop.entity.User;
import com.example.BabyShop.repository.CartRepository;
import com.example.BabyShop.repository.ProductRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class CartService {

    private final CartRepository cartRepository;
    private final ProductRepository productRepository;

    public CartService(CartRepository cartRepository,
                       ProductRepository productRepository) {
        this.cartRepository = cartRepository;
        this.productRepository = productRepository;
    }

    // Lấy giỏ hàng từ session (dùng cho guest)
    @SuppressWarnings("unchecked")
    private List<CartItem> getSessionCart(HttpSession session) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute("cart", cart);
        }
        return cart;
    }

    // Đếm tổng số lượng sản phẩm trong giỏ
    public int totalItemCount(HttpSession session) {
        List<CartItem> cart = getSessionCart(session);
        return cart.stream()
                .mapToInt(CartItem::getQuantity)
                .sum();
    }

    // Thêm sản phẩm vào giỏ
    public void addToCart(HttpSession session, Long productId, String size, int quantity) {
        List<CartItem> cart = getSessionCart(session);
        Product product = productRepository.findById(productId).orElse(null);
        if (product == null) return;

        // Kiểm tra xem sản phẩm + size đã có trong giỏ chưa
        for (CartItem item : cart) {
            if (item.getProduct().getId().equals(productId)
                    && item.getSize().equals(size)) {
                item.setQuantity(item.getQuantity() + quantity);
                session.setAttribute("cart", cart);
                return;
            }
        }

        // Chưa có thì thêm mới
        CartItem newItem = new CartItem();
        newItem.setProduct(product);
        newItem.setSize(size);
        newItem.setQuantity(quantity);
        newItem.setUnitPrice(product.getPrice());
        cart.add(newItem);
        session.setAttribute("cart", cart);
    }

    // Xóa sản phẩm khỏi giỏ theo index
    public void removeFromCart(HttpSession session, int index) {
        List<CartItem> cart = getSessionCart(session);
        if (index >= 0 && index < cart.size()) {
            cart.remove(index);
            session.setAttribute("cart", cart);
        }
    }

    // Cập nhật số lượng
    public void updateQuantity(HttpSession session, int index, int quantity) {
        List<CartItem> cart = getSessionCart(session);
        if (index >= 0 && index < cart.size()) {
            if (quantity <= 0) {
                cart.remove(index);
            } else {
                cart.get(index).setQuantity(quantity);
            }
            session.setAttribute("cart", cart);
        }
    }

    // Tính tổng tiền
    public BigDecimal totalPrice(HttpSession session) {
        List<CartItem> cart = getSessionCart(session);
        return cart.stream()
                .map(item -> item.getUnitPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    // Lấy toàn bộ giỏ hàng
    public List<CartItem> getCart(HttpSession session) {
        return getSessionCart(session);
    }

    // Xóa toàn bộ giỏ hàng (sau khi đặt hàng xong)
    public void clearCart(HttpSession session) {
        session.removeAttribute("cart");
    }
}