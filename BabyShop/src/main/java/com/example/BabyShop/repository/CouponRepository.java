package com.example.BabyShop.repository;

import com.example.BabyShop.entity.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CouponRepository extends JpaRepository<Coupon, Long> {

    // Tìm coupon theo mã code
    Optional<Coupon> findByCode(String code);

    // Chỉ lấy coupon đang active
    java.util.List<Coupon> findByActiveTrue();
}