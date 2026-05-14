package com.example.baithuchanhsession15.controller;

import com.example.baithuchanhsession15.dto.ProductSummaryDTO;
import com.example.baithuchanhsession15.entity.Product;
import com.example.baithuchanhsession15.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller // Đánh dấu đây là một Bean điều hướng (Controller) trong mô hình MVC
@RequiredArgsConstructor // Tự động tạo constructor cho các trường 'final' (Dependency Injection)
public class ProductController {

    private final ProductService productService;

    // Trang chủ: Chuyển hướng người dùng từ '/' sang '/products'
    @GetMapping("/")
    public String index() {
        return "redirect:/products";
    }

    // Hiển thị danh sách sản phẩm với Phân trang và Sắp xếp
    // Lesson 04 & 05: Sử dụng DTO Projection để chỉ hiển thị thông tin cần thiết
    @GetMapping("/products")
    public String listProducts(
            @RequestParam(defaultValue = "0") int page, // Trang hiện tại
            @RequestParam(defaultValue = "5") int size, // Số sản phẩm trên một trang
            Model model) {
        // Gọi service lấy dữ liệu dạng Page của DTO
        Page<ProductSummaryDTO> productPage = productService.getAllProductsProjected(page, size);
        model.addAttribute("productPage", productPage); // Đưa dữ liệu vào model để Thymeleaf sử dụng
        return "products/list"; // Trả về file HTML tại templates/products/list.html
    }

    // Hiển thị form để thêm sản phẩm mới
    @GetMapping("/products/add")
    public String showAddForm(Model model) {
        model.addAttribute("product", new Product()); // Tạo đối tượng trống để liên kết với form (Data Binding)
        return "products/form";
    }

    // Tiếp nhận dữ liệu từ form và lưu vào database
    @PostMapping("/products/save")
    public String saveProduct(@ModelAttribute Product product) {
        productService.saveProduct(product); // Lưu đối tượng xuống DB thông qua Service
        return "redirect:/products"; // Sau khi lưu xong, quay lại trang danh sách
    }

    // Tìm kiếm và lọc sản phẩm linh hoạt (Lesson 06)
    @GetMapping("/products/search")
    public String searchProducts(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            Model model) {
        // Sử dụng Specification để lọc dữ liệu theo nhiều tiêu chí
        Page<Product> searchResult = productService.getFilteredProducts(keyword, category, minPrice, maxPrice, page, size);
        
        // Đưa kết quả và các giá trị tìm kiếm cũ vào Model để hiển thị lại trên Form tìm kiếm
        model.addAttribute("searchResult", searchResult);
        model.addAttribute("keyword", keyword);
        model.addAttribute("category", category);
        model.addAttribute("minPrice", minPrice);
        model.addAttribute("maxPrice", maxPrice);
        return "products/search";
    }
}
