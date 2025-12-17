package com.sale.backend.controller;

import com.sale.backend.dto.CategoryDTO;
import com.sale.backend.entity.Category;
import com.sale.backend.repository.CategoryRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/admin/categories")
@CrossOrigin("*")
public class CategoryController {

    @Autowired
    private CategoryRepository categoryRepository;

    // 1. READ: Lấy danh sách danh mục (Chuyển sang DTO)
    @GetMapping
    public List<CategoryDTO> getAll() {
        return categoryRepository.findAll().stream().map(category -> {
            CategoryDTO dto = new CategoryDTO();
            dto.setId(category.getId());
            dto.setName(category.getName());
            return dto;
        }).collect(Collectors.toList());
    }

    // 2. CREATE: Thêm danh mục mới
    @PostMapping
    public ResponseEntity<CategoryDTO> create(@Valid @RequestBody CategoryDTO categoryDTO) {
        Category category = new Category();
        category.setName(categoryDTO.getName());
        
        Category savedCategory = categoryRepository.save(category);
        
        // Trả về DTO sau khi lưu
        CategoryDTO result = new CategoryDTO();
        result.setId(savedCategory.getId());
        result.setName(savedCategory.getName());
        
        return ResponseEntity.ok(result);
    }

    // 3. UPDATE: Sửa danh mục theo ID
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody CategoryDTO categoryDTO) {
        return categoryRepository.findById(id)
            .map(category -> {
                category.setName(categoryDTO.getName()); 
                categoryRepository.save(category);
                
                return ResponseEntity.ok(Map.of("message", "Cập nhật thành công"));
            })
            .orElse(ResponseEntity.notFound().build());
    }

    // 4. DELETE: Xóa danh mục
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        try {
            categoryRepository.deleteById(id);
            return ResponseEntity.ok(Map.of("message", "Đã xóa danh mục thành công"));
        } catch (Exception e) {
            // Trường hợp danh mục đã có sản phẩm, không cho xóa để tránh lỗi DB
            return ResponseEntity.badRequest().body(Map.of("message", "Không thể xóa danh mục đã có sản phẩm!"));
        }
    }
}