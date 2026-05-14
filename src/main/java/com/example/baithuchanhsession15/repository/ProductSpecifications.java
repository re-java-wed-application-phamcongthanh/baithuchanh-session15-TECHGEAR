package com.example.baithuchanhsession15.repository;

import com.example.baithuchanhsession15.entity.Product;
import org.springframework.data.jpa.domain.Specification;

/**
 * Lesson 06: Specification
 * Lớp này cung cấp các phương thức để xây dựng câu truy vấn động bằng Criteria API.
 * Nó giúp chúng ta lọc dữ liệu linh hoạt mà không cần viết nhiều câu lệnh IF/ELSE trong code.
 */
public class ProductSpecifications {

    // Tạo điều kiện lọc theo tên (LIKE %keyword%)
    public static Specification<Product> hasName(String name) {
        return (root, query, cb) -> 
            (name == null || name.isEmpty()) ? null : cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }

    // Tạo điều kiện lọc theo danh mục (category = value)
    public static Specification<Product> hasCategory(String category) {
        return (root, query, cb) -> 
            (category == null || category.isEmpty()) ? null : cb.equal(root.get("category"), category);
    }

    // Tạo điều kiện lọc theo khoảng giá (min <= price <= max)
    public static Specification<Product> priceBetween(Double min, Double max) {
        return (root, query, cb) -> {
            if (min != null && max != null) return cb.between(root.get("price"), min, max);
            if (min != null) return cb.greaterThanOrEqualTo(root.get("price"), min);
            if (max != null) return cb.lessThanOrEqualTo(root.get("price"), max);
            return null;
        };
    }
}
