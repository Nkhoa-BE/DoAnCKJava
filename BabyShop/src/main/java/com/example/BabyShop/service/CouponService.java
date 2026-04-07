package com.example.BabyShop.service;

import com.example.BabyShop.entity.Coupon;
import com.example.BabyShop.repository.CouponRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CouponService {

    private final CouponRepository couponRepository;

    public List<Coupon> getAllCoupons() {
        return couponRepository.findAll();
    }

    public Coupon getCouponById(Long id) {
        return couponRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy coupon ID: " + id));
    }

    // Kiểm tra mã giảm giá có hợp lệ không
    // orderAmount: tổng tiền đơn hàng trước khi giảm
    public Coupon validateCoupon(String code, BigDecimal orderAmount) {
        Coupon coupon = couponRepository.findByCode(code)
                .orElseThrow(() -> new RuntimeException("Mã giảm giá không tồn tại!"));

        // Kiểm tra còn active không
        if (!coupon.getActive()) {
            throw new RuntimeException("Mã giảm giá đã bị vô hiệu hóa!");
        }

        // Kiểm tra hết hạn chưa
        if (coupon.getExpiryDate() != null &&
                coupon.getExpiryDate().isBefore(LocalDate.now())) {
            throw new RuntimeException("Mã giảm giá đã hết hạn!");
        }

        // Kiểm tra đã dùng hết lượt chưa
        if (coupon.getMaxUses() != null &&
                coupon.getUsedCount() >= coupon.getMaxUses()) {
            throw new RuntimeException("Mã giảm giá đã hết lượt sử dụng!");
        }

        // Kiểm tra đơn hàng có đủ giá trị tối thiểu không
        if (orderAmount.compareTo(coupon.getMinOrderValue()) < 0) {
            throw new RuntimeException("Đơn hàng tối thiểu "
                    + coupon.getMinOrderValue() + "đ để dùng mã này!");
        }

        return coupon;
    }

    // Tính số tiền được giảm
    public BigDecimal calculateDiscount(Coupon coupon, BigDecimal orderAmount) {
        if (coupon.getDiscountType() == Coupon.DiscountType.PERCENT) {
            // Ví dụ: giảm 20% đơn 500k → giảm 100k
            return orderAmount
                    .multiply(coupon.getDiscountValue())
                    .divide(BigDecimal.valueOf(100));
        } else {
            // Giảm số tiền cố định, không được giảm nhiều hơn tổng đơn
            return coupon.getDiscountValue().min(orderAmount);
        }
    }

    public Coupon saveCoupon(Coupon coupon) {
        return couponRepository.save(coupon);
    }

    // Tăng usedCount lên 1 sau khi dùng
    public void incrementUsedCount(Long couponId) {
        Coupon coupon = getCouponById(couponId);
        coupon.setUsedCount(coupon.getUsedCount() + 1);
        couponRepository.save(coupon);
    }

    public void deleteCoupon(Long id) {
        getCouponById(id);
        couponRepository.deleteById(id);
    }
}