package com.sale.backend.controller;

import com.sale.backend.dto.ProductDTO;
import com.sale.backend.entity.Product;
import com.sale.backend.entity.Category;
import com.sale.backend.repository.ProductRepository;
import com.sale.backend.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class ProductController {

    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private CategoryRepository categoryRepository;

    // --- API CÔNG KHAI ---

    @GetMapping("/api/products")
    public List<ProductDTO> getAllPublic() {
        return getAllDTOs();
    }

    // MỚI: API lấy chi tiết 1 sản phẩm cho trang ProductDetail
    // URL: http://localhost:8080/api/products/{id}
    @GetMapping("/api/products/{id}")
    public ResponseEntity<ProductDTO> getById(@PathVariable Long id) {
        return productRepository.findById(id)
                .map(this::convertToDTO) // Chuyển Entity sang DTO
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // --- API QUẢN TRỊ ---

    @GetMapping("/api/admin/products")
    public List<ProductDTO> getAllAdmin() {
        return getAllDTOs();
    }

    @PostMapping("/api/admin/products")
    public ResponseEntity<?> create(@RequestBody ProductDTO dto) {
        Product p = new Product();
        p.setName(dto.getName());
        p.setPrice(dto.getPrice());
        p.setDescription(dto.getDescription());
        p.setImageUrl(dto.getImageUrl());
        Category c = categoryRepository.findById(dto.getCategoryId()).orElse(null);
        p.setCategory(c);
        productRepository.save(p);
        return ResponseEntity.ok(Map.of("message", "Thêm sản phẩm thành công!"));
    }

    @PutMapping("/api/admin/products/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody ProductDTO dto) {
        return productRepository.findById(id).map(p -> {
            p.setName(dto.getName());
            p.setPrice(dto.getPrice());
            p.setDescription(dto.getDescription());
            p.setImageUrl(dto.getImageUrl());
            Category c = categoryRepository.findById(dto.getCategoryId()).orElse(null);
            p.setCategory(c);
            productRepository.save(p);
            return ResponseEntity.ok(Map.of("message", "Cập nhật sản phẩm thành công!"));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/api/admin/products/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        productRepository.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Đã xóa sản phẩm thành công!"));
    }

    // --- HÀM BỔ TRỢ (HELPER METHODS) ---

    // Chuyển đổi toàn bộ danh sách
    private List<ProductDTO> getAllDTOs() {
        return productRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // Chuyển đổi một Entity đơn lẻ sang DTO (Dùng chung cho cả List và Single Object)
    private ProductDTO convertToDTO(Product p) {
        ProductDTO dto = new ProductDTO();
        dto.setId(p.getId());
        dto.setName(p.getName());
        dto.setPrice(p.getPrice());
        dto.setImageUrl(p.getImageUrl());
        dto.setDescription(p.getDescription());
        if (p.getCategory() != null) {
            dto.setCategoryId(p.getCategory().getId());
            dto.setCategoryName(p.getCategory().getName());
        }
        return dto;
    }
}