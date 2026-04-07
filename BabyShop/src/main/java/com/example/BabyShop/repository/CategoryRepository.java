package com.example.BabyShop.repository;

import com.example.BabyShop.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {

    // Tìm category theo tên (dùng khi kiểm tra trùng tên)
    Optional<Category> findByName(String name);

    // Kiểm tra tên đã tồn tại chưa
    boolean existsByName(String name);
}