package com.sale.backend.controller;

import com.sale.backend.dto.CartItemDTO;
import com.sale.backend.entity.*;
import com.sale.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/cart")
@CrossOrigin("*")
public class CartController {

    @Autowired private CartItemRepository cartItemRepository;
    @Autowired private ProductRepository productRepository;
    @Autowired private UserRepository userRepository;

    // 1. Lấy giỏ hàng của một User
    @GetMapping("/{userId}")
    public List<CartItemDTO> getCart(@PathVariable Long userId) {
        return cartItemRepository.findByUserId(userId).stream().map(item -> {
            CartItemDTO dto = new CartItemDTO();
            dto.setId(item.getId());
            dto.setProductId(item.getProduct().getId());
            dto.setProductName(item.getProduct().getName());
            dto.setImageUrl(item.getProduct().getImageUrl());
            dto.setPrice(item.getProduct().getPrice());
            dto.setQuantity(item.getQuantity());
            return dto;
        }).collect(Collectors.toList());
    }

    // 2. Thêm vào giỏ hàng
    @PostMapping("/add")
        public ResponseEntity<?> addToCart(@RequestBody Map<String, Object> params) {
            // IN GIÁ TRỊ NHẬN ĐƯỢC RA CONSOLE NETBEANS ĐỂ KIỂM TRA
            System.out.println("Dữ liệu nhận được: " + params);

            try {
                Object userIdObj = params.get("userId");
                Object productIdObj = params.get("productId");

                // Kiểm tra xem có bị null ngay từ đầu không
                if (userIdObj == null || productIdObj == null) {
                    return ResponseEntity.badRequest().body(Map.of("message", "Lỗi: userId hoặc productId gửi lên bị NULL"));
                }

                // Ép kiểu an toàn
                Long userId = Long.valueOf(userIdObj.toString());
                Long productId = Long.valueOf(productIdObj.toString());
                int quantity = Integer.parseInt(params.getOrDefault("quantity", 1).toString());

                User user = userRepository.findById(userId)
                        .orElseThrow(() -> new RuntimeException("User không tồn tại ID: " + userId));
                Product product = productRepository.findById(productId)
                        .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại ID: " + productId));

                CartItem existingItem = cartItemRepository.findByUserIdAndProductId(userId, productId);

                if (existingItem != null) {
                    existingItem.setQuantity(existingItem.getQuantity() + quantity);
                    cartItemRepository.save(existingItem);
                } else {
                    CartItem newItem = new CartItem();
                    newItem.setUser(user);
                    newItem.setProduct(product);
                    newItem.setQuantity(quantity);
                    cartItemRepository.save(newItem);
                }
                return ResponseEntity.ok(Map.of("message", "Thêm thành công"));

            } catch (Exception e) {
                System.err.println("LỖI CHI TIẾT: " + e.getMessage());
                return ResponseEntity.status(500).body(Map.of("message", "Server Error: " + e.getMessage()));
            }
        }

    // 3. Xóa món hàng
    @DeleteMapping("/{id}")
    public ResponseEntity<?> remove(@PathVariable Long id) {
        try {
            cartItemRepository.deleteById(id);
            return ResponseEntity.ok(Map.of("message", "Đã xóa sản phẩm khỏi giỏ hàng"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of("message", "Lỗi khi xóa"));
        }
    }
}