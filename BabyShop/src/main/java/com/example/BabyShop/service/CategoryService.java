package com.example.BabyShop.service;

import com.example.BabyShop.entity.Category;
import com.example.BabyShop.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service              // Báo với Spring: "đây là class Service, hãy quản lý nó"
@RequiredArgsConstructor  // Lombok tự tạo constructor có tham số → thay thế @Autowired
public class CategoryService {

    // Spring tự inject CategoryRepository vào đây
    // vì có @RequiredArgsConstructor + final
    private final CategoryRepository categoryRepository;

    // Lấy tất cả danh mục
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    // Tìm 1 danh mục theo ID
    // orElseThrow: nếu không tìm thấy → ném ra lỗi thay vì trả về null
    public Category getCategoryById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy danh mục ID: " + id));
    }

    // Thay thế method saveCategory trong CategoryService.java
    public Category saveCategory(Category category) {
        // Khi thêm mới (id == null): kiểm tra tên trùng
        if (category.getId() == null && categoryRepository.existsByName(category.getName())) {
            throw new RuntimeException("Tên danh mục '" + category.getName() + "' đã tồn tại!");
        }
        return categoryRepository.save(category);
    }

    // Cập nhật danh mục
    public Category updateCategory(Long id, Category updatedCategory) {
        // Lấy category cũ từ DB trước
        Category existing = getCategoryById(id);
        // Chỉ cập nhật các trường cần thiết
        existing.setName(updatedCategory.getName());
        existing.setDescription(updatedCategory.getDescription());
        existing.setImageUrl(updatedCategory.getImageUrl());
        // save() với object đã có ID → Hibernate tự hiểu là UPDATE
        return categoryRepository.save(existing);
    }

    // Xóa danh mục
    public void deleteCategory(Long id) {
        // Kiểm tra tồn tại trước khi xóa
        getCategoryById(id);
        categoryRepository.deleteById(id);
    }
}