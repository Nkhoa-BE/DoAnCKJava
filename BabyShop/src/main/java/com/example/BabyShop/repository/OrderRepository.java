package com.example.BabyShop.repository;

import com.example.BabyShop.entity.Order;
import com.example.BabyShop.entity.Order.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Lấy đơn hàng theo user
    List<Order> findByUserId(Long userId);

    // Lọc theo trạng thái
    List<Order> findByStatus(OrderStatus status);

    // Thống kê doanh thu theo khoảng thời gian
    @Query("SELECT SUM(o.totalAmount) FROM Order o " +
            "WHERE o.createdAt BETWEEN :start AND :end " +
            "AND o.status = 'COMPLETED'")
    BigDecimal sumRevenueByDateRange(LocalDateTime start, LocalDateTime end);

    // Đếm đơn hàng theo trạng thái (dùng cho dashboard)
    long countByStatus(OrderStatus status);
}