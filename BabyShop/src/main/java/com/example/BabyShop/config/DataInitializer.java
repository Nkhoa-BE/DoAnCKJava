package com.example.BabyShop.config;

import com.example.BabyShop.entity.Category;
import com.example.BabyShop.entity.Product;
import com.example.BabyShop.repository.CategoryRepository;
import com.example.BabyShop.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public DataInitializer(ProductRepository productRepository,
                           CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void run(String... args) {
        if (productRepository.count() > 0) return;

        // ===== TẠO CATEGORY =====
        Category tops = new Category();
        tops.setName("Áo");
        tops.setDescription("Áo các loại");
        tops.setImageUrl("");
        categoryRepository.save(tops);

        Category bottoms = new Category();
        bottoms.setName("Quần");
        bottoms.setDescription("Quần các loại");
        bottoms.setImageUrl("");
        categoryRepository.save(bottoms);

        Category dresses = new Category();
        dresses.setName("Váy");
        dresses.setDescription("Váy các loại");
        dresses.setImageUrl("");
        categoryRepository.save(dresses);

        // ===== ÁO =====
        Product p1 = new Product();
        p1.setName("Áo Thun Bé Gái");
        p1.setPrice(new BigDecimal("299000"));
        p1.setImageUrl("/images/products/ao_thun.jpg");
        p1.setDescription("Áo thun cotton mềm mại, chất liệu thoáng mát.");
        p1.setSize("2-3Y,4-5Y,6-7Y,8-9Y");
        p1.setGender(Product.Gender.GIRL);
        p1.setCategory(tops);
        p1.setStockQuantity(50);
        productRepository.save(p1);

        Product p2 = new Product();
        p2.setName("Áo Hoodie Bé Yêu");
        p2.setPrice(new BigDecimal("399000"));
        p2.setImageUrl("/images/products/hoodie.jpg");
        p2.setDescription("Áo hoodie ấm áp, chất liệu cotton cao cấp.");
        p2.setSize("2-3Y,4-5Y,6-7Y,8-9Y");
        p2.setGender(Product.Gender.UNISEX);
        p2.setCategory(tops);
        p2.setStockQuantity(50);
        productRepository.save(p2);

        Product p3 = new Product();
        p3.setName("Áo Thun Bé Trai");
        p3.setPrice(new BigDecimal("279000"));
        p3.setImageUrl("/images/products/ao_thun_be_trai.jpg");
        p3.setDescription("Áo thun thoải mái, năng động cho bé trai.");
        p3.setSize("2-3Y,4-5Y,6-7Y,8-9Y");
        p3.setGender(Product.Gender.BOY);
        p3.setCategory(tops);
        p3.setStockQuantity(50);
        productRepository.save(p3);

        Product p4 = new Product();
        p4.setName("Áo Khoác Nhẹ");
        p4.setPrice(new BigDecimal("369000"));
        p4.setImageUrl("/images/products/ao_khoac.jpg");
        p4.setDescription("Áo khoác nhẹ, ấm áp cho mùa đông.");
        p4.setSize("2-3Y,4-5Y,6-7Y,8-9Y");
        p4.setGender(Product.Gender.UNISEX);
        p4.setCategory(tops);
        p4.setStockQuantity(50);
        productRepository.save(p4);

        // ===== QUẦN =====
        Product p5 = new Product();
        p5.setName("Quần Short Jean Xanh");
        p5.setPrice(new BigDecimal("349000"));
        p5.setImageUrl("/images/products/quan_jean_xanh.jpg");
        p5.setDescription("Quần short jeans nhẹ nhàng, thoải mái cho bé vận động cả ngày.");
        p5.setSize("2-3Y,4-5Y,6-7Y,8-9Y");
        p5.setGender(Product.Gender.UNISEX);
        p5.setCategory(bottoms);
        p5.setStockQuantity(50);
        productRepository.save(p5);

        Product p6 = new Product();
        p6.setName("Quần Dài Thể Thao");
        p6.setPrice(new BigDecimal("329000"));
        p6.setImageUrl("/images/products/quan_the_thao.jpg");
        p6.setDescription("Quần dài thoải mái, dễ dàng phối đồ cho bé.");
        p6.setSize("2-3Y,4-5Y,6-7Y,8-9Y");
        p6.setGender(Product.Gender.UNISEX);
        p6.setCategory(bottoms);
        p6.setStockQuantity(50);
        productRepository.save(p6);

        Product p7 = new Product();
        p7.setName("Quần Jogger Năng Động");
        p7.setPrice(new BigDecimal("359000"));
        p7.setImageUrl("/images/products/jogger.jpg");
        p7.setDescription("Quần jogger thoải mái cho bé chơi thể thao.");
        p7.setSize("2-3Y,4-5Y,6-7Y,8-9Y");
        p7.setGender(Product.Gender.UNISEX);
        p7.setCategory(bottoms);
        p7.setStockQuantity(50);
        productRepository.save(p7);

        Product p8 = new Product();
        p8.setName("Quần Short Bé Trai");
        p8.setPrice(new BigDecimal("339000"));
        p8.setImageUrl("/images/products/short_be_trai.jpg");
        p8.setDescription("Quần short tiện lợi, phong cách năng động.");
        p8.setSize("2-3Y,4-5Y,6-7Y,8-9Y");
        p8.setGender(Product.Gender.BOY);
        p8.setCategory(bottoms);
        p8.setStockQuantity(50);
        productRepository.save(p8);

        // ===== VÁY =====
        Product p9 = new Product();
        p9.setName("Váy Hoa Mùa Hè");
        p9.setPrice(new BigDecimal("449000"));
        p9.setImageUrl("/images/products/vay_hoa.jpg");
        p9.setDescription("Váy hoa xinh xắn cho bé gái, mềm mại và thoáng mát.");
        p9.setSize("2-3Y,4-5Y,6-7Y");
        p9.setGender(Product.Gender.GIRL);
        p9.setCategory(dresses);
        p9.setStockQuantity(50);
        productRepository.save(p9);

        Product p10 = new Product();
        p10.setName("Váy Công Chúa");
        p10.setPrice(new BigDecimal("599000"));
        p10.setImageUrl("/images/products/vay_cong_chua.jpg");
        p10.setDescription("Váy công chúa sang trọng cho các dịp đặc biệt.");
        p10.setSize("2-3Y,4-5Y,6-7Y");
        p10.setGender(Product.Gender.GIRL);
        p10.setCategory(dresses);
        p10.setStockQuantity(30);
        productRepository.save(p10);

        Product p11 = new Product();
        p11.setName("Váy Chấm Bi Dễ Thương");
        p11.setPrice(new BigDecimal("389000"));
        p11.setImageUrl("/images/products/vay_cham_bi.jpg");
        p11.setDescription("Váy chấm bi cổ điển, đáng yêu cho bé gái.");
        p11.setSize("2-3Y,4-5Y,6-7Y");
        p11.setGender(Product.Gender.GIRL);
        p11.setCategory(dresses);
        p11.setStockQuantity(40);
        productRepository.save(p11);

        Product p12 = new Product();
        p12.setName("Bộ đồ liền thân lông ấm hình thú");
        p12.setPrice(new BigDecimal("459000"));
        p12.setImageUrl("/images/products/ao_bong.jpg");
        p12.setDescription("Bộ đồ liền thân lông ấm, mềm mại, giữ ấm tốt, thiết kế dễ thương cho bé.");
        p12.setSize("0-1Y,1-2Y,2-3Y");
        p12.setGender(Product.Gender.UNISEX);
        p12.setCategory(tops);
        p12.setStockQuantity(25);
        productRepository.save(p12);
    }
}