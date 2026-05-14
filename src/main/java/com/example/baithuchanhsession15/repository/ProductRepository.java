package com.example.baithuchanhsession15.repository;

import com.example.baithuchanhsession15.dto.ProductSummaryDTO;
import com.example.baithuchanhsession15.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>, org.springframework.data.jpa.repository.JpaSpecificationExecutor<Product> {
    /**
     * JpaRepository: Cung cấp các phương thức CRUD cơ bản (save, findAll, deleteById...)
     * JpaSpecificationExecutor: Cho phép thực hiện các truy vấn động bằng Specification (Lesson 06)
     */

    // Lesson 02: Method Query - Spring Data JPA tự động sinh câu lệnh SQL dựa trên tên phương thức (tìm theo tên có chứa keyword)
    List<Product> findByNameContaining(String keyword);

    // Lesson 03: Custom Query - Sử dụng @Query để viết câu lệnh JPQL tùy chỉnh (truy vấn trên đối tượng Product)
    @Query("SELECT p FROM Product p WHERE p.price >= :minPrice")
    List<Product> findProductsMinPrice(@Param("minPrice") double minPrice);

    // Lesson 05: DTO Projection - Sử dụng 'new' để trả về dữ liệu dưới dạng DTO thay vì toàn bộ Entity Product
    // Giúp tối ưu hóa bộ nhớ và hiệu suất khi chỉ cần một vài trường thông tin.
    @Query("SELECT new com.example.baithuchanhsession15.dto.ProductSummaryDTO(p.name, p.price, p.stock, p.category) FROM Product p")
    Page<ProductSummaryDTO> findAllProjectedBy(Pageable pageable);

    // Lesson 04: Paging & Sorting - Tìm kiếm theo tên có hỗ trợ phân trang (Pageable)
    Page<Product> findByNameContaining(String keyword, Pageable pageable);
}
