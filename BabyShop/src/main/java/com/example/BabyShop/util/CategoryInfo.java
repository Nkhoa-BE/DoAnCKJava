package com.example.BabyShop.util;

import java.util.List;

public record CategoryInfo(String id, String name, String icon) {

    public static final List<CategoryInfo> ALL = List.of(
            new CategoryInfo("all", "Tất cả sản phẩm", ""),
            new CategoryInfo("tops", "Áo", ""),
            new CategoryInfo("bottoms", "Quần", ""),
            new CategoryInfo("dresses", "Váy", "")
    );
}
