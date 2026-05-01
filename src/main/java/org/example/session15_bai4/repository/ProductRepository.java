package com.example.demo.repository;

import com.example.demo.model.Product;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {

    /*
        Giảm giá hàng loạt sản phẩm:
        - Chỉ áp dụng cho category được chọn
        - Chỉ áp dụng sản phẩm ACTIVE
        - Công thức:
          newPrice = oldPrice - (oldPrice * discountPercentage / 100)

        Hàm trả về int:
        - 0: không có sản phẩm nào được cập nhật
        - >0: số sản phẩm đã được cập nhật
    */
    @Transactional
    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("UPDATE Product p " +
            "SET p.price = p.price - (p.price * :discountPercentage / 100) " +
            "WHERE p.category = :categoryName " +
            "AND p.status = 'ACTIVE'")
    int updatePriceByCategory(
            @Param("categoryName") String categoryName,
            @Param("discountPercentage") Double discountPercentage
    );
}