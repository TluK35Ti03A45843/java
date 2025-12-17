package com.sale.backend.repository;

import com.sale.backend.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {

    /**
     * Tìm danh sách tất cả món hàng trong giỏ của một User cụ thể.
     * Dùng để hiển thị giỏ hàng trên Frontend.
     */
    List<CartItem> findByUserId(Long userId);

    /**
     * Tìm một món hàng cụ thể của một User.
     * Dùng để kiểm tra: Nếu sản phẩm đã có trong giỏ thì tăng số lượng, 
     * nếu chưa có thì mới thêm dòng mới.
     */
    CartItem findByUserIdAndProductId(Long userId, Long productId);
    
    /**
     * Xóa toàn bộ giỏ hàng của User sau khi họ thanh toán thành công.
     */
    void deleteByUserId(Long userId);
}