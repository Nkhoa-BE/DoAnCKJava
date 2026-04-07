package com.example.BabyShop.service;

import com.example.BabyShop.entity.Product;
import com.example.BabyShop.repository.CategoryRepository;
import com.example.BabyShop.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    // Lấy tất cả sản phẩm
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // Chỉ lấy sản phẩm đang bán (active = true)
    public List<Product> getActiveProducts() {
        return productRepository.findByActiveTrue();
    }

    // Tìm sản phẩm theo ID
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sản phẩm ID: " + id));
    }

    // Tìm kiếm theo tên
    public List<Product> searchByName(String keyword) {
        return productRepository.findByNameContainingIgnoreCase(keyword);
    }

    // Lấy sản phẩm theo danh mục
    public List<Product> getProductsByCategory(Long categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }

    // Thêm sản phẩm mới
    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    // Cập nhật sản phẩm
    public Product updateProduct(Long id, Product updatedProduct) {
        Product existing = getProductById(id);
        existing.setName(updatedProduct.getName());
        existing.setDescription(updatedProduct.getDescription());
        existing.setPrice(updatedProduct.getPrice());
        existing.setSalePrice(updatedProduct.getSalePrice());
        existing.setStockQuantity(updatedProduct.getStockQuantity());
        existing.setSize(updatedProduct.getSize());
        existing.setGender(updatedProduct.getGender());
        existing.setCategory(updatedProduct.getCategory());
        // Chỉ cập nhật ảnh nếu có ảnh mới
        if (updatedProduct.getImageUrl() != null) {
            existing.setImageUrl(updatedProduct.getImageUrl());
        }
        return productRepository.save(existing);
    }

    // Xóa mềm: không xóa khỏi DB, chỉ đánh dấu active = false
    // → Lịch sử đơn hàng vẫn còn nguyên, không bị lỗi
    public void softDeleteProduct(Long id) {
        Product product = getProductById(id);
        product.setActive(false);
        productRepository.save(product);
    }

    // Xóa cứng: xóa hẳn khỏi DB (dùng khi admin muốn xóa hoàn toàn)
    public void deleteProduct(Long id) {
        getProductById(id); // kiểm tra tồn tại
        productRepository.deleteById(id);
    }
}