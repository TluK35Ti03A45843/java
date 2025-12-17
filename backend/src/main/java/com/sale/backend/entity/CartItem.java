package com.sale.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "cart_items")
@Data
public class CartItem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user; // Giỏ hàng của ai?

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product; // Sản phẩm nào?

    private int quantity; // Số lượng bao nhiêu?
}