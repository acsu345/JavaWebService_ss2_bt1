package org.example.session02.bt1.controller;

import lombok.RequiredArgsConstructor;
import org.example.session02.bt1.entity.Product;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    @GetMapping("/hot-products")
    public List<Product> getHotProducts() {
        List<Product> products = new ArrayList<>();
        products.add(new Product("HP001", "Áo thun 'Code is Life'", 199.000));
        products.add(new Product("HP002", "Móc khóa 'Bug Free'", 99.000));
        
        // Trả về trực tiếp danh sách đối tượng. 
        // Spring Boot sẽ tự động chuyển đổi List thành định dạng JSON.
        return products;
    }
}
