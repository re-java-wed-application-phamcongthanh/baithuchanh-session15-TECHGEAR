package com.example.baithuchanhsession15.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Lesson 05: DTO Projection
 * Lớp này được dùng để hứng dữ liệu từ câu truy vấn @Query trong Repository.
 * Nó giúp chúng ta chỉ lấy ra các cột cần thiết (name, price, stock, category) 
 * thay vì tải toàn bộ thông tin của Entity Product từ database.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProductSummaryDTO {
    private String name;
    private Double price;
    private Integer stock;
    private String category;
}
