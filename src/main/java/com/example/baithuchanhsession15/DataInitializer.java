package com.example.baithuchanhsession15;

import com.example.baithuchanhsession15.entity.Product;
import com.example.baithuchanhsession15.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component // Đánh dấu lớp này là một Component để Spring tự động phát hiện và quản lý
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final ProductRepository productRepository;

    /**
     * Phương thức run() sẽ được Spring Boot gọi ngay sau khi ứng dụng khởi động thành công.
     */
    @Override
    public void run(String... args) throws Exception {
        // Kiểm tra nếu trong database chưa có sản phẩm nào thì mới nạp dữ liệu mẫu
        if (productRepository.count() == 0) {
            productRepository.saveAll(Arrays.asList(
                Product.builder().name("NVIDIA GeForce RTX 4090").price(1599.99).stock(10).category("GPU").build(),
                Product.builder().name("AMD Ryzen 9 7950X").price(699.00).stock(25).category("CPU").build(),
                // ... (các sản phẩm khác)
                Product.builder().name("Intel Core i9-13900K").price(589.00).stock(15).category("CPU").build(),
                Product.builder().name("ASUS ROG Maximus Z790 Hero").price(629.99).stock(8).category("Motherboard").build(),
                Product.builder().name("Corsair Dominator Platinum 32GB DDR5").price(214.99).stock(50).category("RAM").build(),
                Product.builder().name("Samsung 990 Pro 2TB NVMe").price(169.99).stock(100).category("SSD").build(),
                Product.builder().name("Razer Blade 16 Laptop").price(3599.99).stock(5).category("Laptop").build(),
                Product.builder().name("Logitech G Pro X Superlight").price(149.99).stock(40).category("Peripheral").build(),
                Product.builder().name("NVIDIA GeForce RTX 4080").price(1199.99).stock(12).category("GPU").build(),
                Product.builder().name("AMD Radeon RX 7900 XTX").price(999.99).stock(20).category("GPU").build()
            ));
            System.out.println("Test data initialized!");
        }
    }
}
