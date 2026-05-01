package com.example.demo.service;

import com.example.demo.exception.ProductUpdateException;
import com.example.demo.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public String applyDiscount(String categoryName, Double discountPercentage) {

        /*
            Bẫy 1:
            Chặn tên danh mục bị null hoặc rỗng.
        */
        if (categoryName == null || categoryName.trim().isEmpty()) {
            throw new ProductUpdateException("Tên danh mục không được để trống");
        }

        /*
            Bẫy 2:
            Chặn phần trăm giảm giá không hợp lệ.
            Nếu discountPercentage âm hoặc lớn hơn 100 thì không cập nhật database.
        */
        if (discountPercentage == null || discountPercentage < 0 || discountPercentage > 100) {
            throw new ProductUpdateException("Phần trăm giảm giá không hợp lệ");
        }

        /*
            Gọi Repository để cập nhật trực tiếp xuống database.
        */
        int updatedRows = productRepository.updatePriceByCategory(categoryName, discountPercentage);

        /*
            Bẫy 3:
            Nếu không có sản phẩm nào được cập nhật,
            không được báo thành công 0 sản phẩm.
        */
        if (updatedRows == 0) {
            throw new ProductUpdateException("Không tìm thấy sản phẩm nào để cập nhật");
        }

        return "Cập nhật thành công " + updatedRows + " sản phẩm";
    }
}