package com.example.BabyShop.repository;

import com.example.BabyShop.entity.Product;
import com.example.BabyShop.entity.Product.Gender;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // Lấy sản phẩm theo danh mục
    List<Product> findByCategoryId(Long categoryId);

    // Tìm kiếm theo tên (không phân biệt hoa thường)
    List<Product> findByNameContainingIgnoreCase(String name);

    // Lọc theo giới tính
    List<Product> findByGender(Gender gender);

    // Chỉ lấy sản phẩm đang active
    List<Product> findByActiveTrue();

    // Top 5 sản phẩm (dùng cho thống kê)
    @Query("SELECT p FROM Product p ORDER BY p.stockQuantity ASC")
    List<Product> findLowStockProducts();
}