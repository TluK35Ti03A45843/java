package com.sale.backend.repository;

import com.sale.backend.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    // YÊU CẦU: Tìm kiếm theo tên VÀ khoảng giá (2 tiêu chí)
    List<Product> findByNameContainingAndPriceBetween(String name, Double minPrice, Double maxPrice);
}