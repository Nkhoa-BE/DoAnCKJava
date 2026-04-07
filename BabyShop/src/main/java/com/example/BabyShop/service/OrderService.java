package com.example.BabyShop.service;

import com.example.BabyShop.entity.*;
import com.example.BabyShop.entity.Order.OrderStatus;
import com.example.BabyShop.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final CouponService couponService;

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy đơn hàng ID: " + id));
    }

    public List<Order> getOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId);
    }

    public List<Order> getOrdersByStatus(OrderStatus status) {
        return orderRepository.findByStatus(status);
    }

    // @Transactional: nếu có lỗi ở bất kỳ bước nào
    // → rollback toàn bộ, không lưu dữ liệu nửa vời vào DB
    @Transactional
    public Order createOrder(Order order, String couponCode) {
        // Tính tổng tiền từ các sản phẩm
        BigDecimal total = order.getOrderItems().stream()
                .map(item -> item.getUnitPrice()
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // Áp dụng mã giảm giá nếu có
        if (couponCode != null && !couponCode.isBlank()) {
            Coupon coupon = couponService.validateCoupon(couponCode, total);
            BigDecimal discount = couponService.calculateDiscount(coupon, total);
            total = total.subtract(discount);
            order.setCoupon(coupon);
            // Tăng số lượt đã dùng
            couponService.incrementUsedCount(coupon.getId());
        }

        order.setTotalAmount(total);
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus(OrderStatus.PENDING);
        return orderRepository.save(order);
    }

    // Admin cập nhật trạng thái đơn hàng
    public Order updateOrderStatus(Long id, OrderStatus newStatus) {
        Order order = getOrderById(id);
        order.setStatus(newStatus);
        return orderRepository.save(order);
    }

    // Thống kê doanh thu
    public BigDecimal getRevenue(LocalDateTime start, LocalDateTime end) {
        BigDecimal revenue = orderRepository.sumRevenueByDateRange(start, end);
        // Trả về 0 thay vì null nếu chưa có đơn nào
        return revenue != null ? revenue : BigDecimal.ZERO;
    }

    // Đếm đơn theo từng trạng thái (dùng cho dashboard)
    public long countByStatus(OrderStatus status) {
        return orderRepository.countByStatus(status);
    }
}