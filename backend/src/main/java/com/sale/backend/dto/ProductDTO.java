package com.sale.backend.dto;

import lombok.Data;

@Data
public class ProductDTO {
    private Long id;
    private String name;
    private Double price;
    private String description;
    private String imageUrl;
    private Long categoryId; // Chỉ nhận ID từ Frontend
    
    private String categoryName; // Trả về tên để hiển thị lên bảng
}