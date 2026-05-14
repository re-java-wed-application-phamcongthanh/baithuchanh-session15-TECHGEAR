package com.example.baithuchanhsession15.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity // Đánh dấu đây là một thực thể JPA, sẽ được ánh xạ xuống bảng trong DB
@Table(name = "products") // Chỉ định tên bảng trong cơ sở dữ liệu là 'products'
@Getter // Lombok tự động tạo các phương thức Getter
@Setter // Lombok tự động tạo các phương thức Setter
@NoArgsConstructor // Lombok tạo constructor không tham số (bắt buộc cho JPA)
@AllArgsConstructor // Lombok tạo constructor đầy đủ tham số
@Builder // Hỗ trợ khởi tạo đối tượng theo pattern Builder (ví dụ: Product.builder().name(...).build())
public class Product {

    @Id // Đánh dấu trường này là khóa chính (Primary Key)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Khóa chính tự động tăng (Auto Increment)
    private Long id;

    @Column(nullable = false) // Ràng buộc cột này không được phép để trống (NOT NULL)
    private String name;

    @Column(nullable = false)
    private Double price;

    @Column(nullable = false)
    private Integer stock;

    @Column(nullable = false)
    private String category;

    @CreationTimestamp // Tự động lấy thời gian hiện tại khi bản ghi được tạo lần đầu
    @Column(name = "created_at", updatable = false) // Ánh xạ tên cột và không cho phép cập nhật sau khi tạo
    private LocalDateTime createdAt;
}
