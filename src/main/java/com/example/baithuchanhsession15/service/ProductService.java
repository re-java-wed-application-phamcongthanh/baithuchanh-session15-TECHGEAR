package com.example.baithuchanhsession15.service;

import com.example.baithuchanhsession15.dto.ProductSummaryDTO;
import com.example.baithuchanhsession15.entity.Product;
import com.example.baithuchanhsession15.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service // Đánh dấu lớp này thuộc tầng nghiệp vụ (Service Layer)
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    /**
     * Lesson 05: Lấy danh sách sản phẩm dưới dạng DTO Projection
     * Lesson 04: Áp dụng Phân trang (Pageable) và Sắp xếp (Sort)
     */
    public Page<ProductSummaryDTO> getAllProductsProjected(int page, int size) {
        // Tạo yêu cầu phân trang: trang số 'page', mỗi trang 'size' phần tử, sắp xếp theo giá giảm dần
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("price").descending());
        return productRepository.findAllProjectedBy(pageRequest);
    }

    // Lưu một sản phẩm vào cơ sở dữ liệu
    public void saveProduct(Product product) {
        productRepository.save(product);
    }

    // Lesson 02: Tìm kiếm theo tên (không phân trang)
    public List<Product> searchByName(String keyword) {
        return productRepository.findByNameContaining(keyword);
    }

    // Lesson 03: Tìm kiếm sản phẩm có giá lớn hơn mức chỉ định
    public List<Product> getProductsAbovePrice(double minPrice) {
        return productRepository.findProductsMinPrice(minPrice);
    }

    /**
     * Lesson 06: Lọc sản phẩm nâng cao sử dụng Specification
     * Cho phép kết hợp nhiều điều kiện: Tên, Danh mục, Giá tối thiểu, Giá tối đa
     */
    public Page<Product> getFilteredProducts(String name, String category, Double minPrice, Double maxPrice, int page, int size) {
        // Tạo cấu hình phân trang
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by("price").descending());
        
        // Kết hợp các điều kiện lọc (Nếu tham số null, Specification sẽ bỏ qua điều kiện đó)
        org.springframework.data.jpa.domain.Specification<Product> spec = org.springframework.data.jpa.domain.Specification.where(com.example.baithuchanhsession15.repository.ProductSpecifications.hasName(name))
                .and(com.example.baithuchanhsession15.repository.ProductSpecifications.hasCategory(category))
                .and(com.example.baithuchanhsession15.repository.ProductSpecifications.priceBetween(minPrice, maxPrice));
        
        // Thực hiện truy vấn với Specification và Pageable
        return productRepository.findAll(spec, pageRequest);
    }
}
