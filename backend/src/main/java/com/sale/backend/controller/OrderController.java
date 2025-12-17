package com.sale.backend.controller;

import com.sale.backend.dto.OrderDTO;
import com.sale.backend.dto.OrderItemDTO;
import com.sale.backend.dto.RevenueDTO;
import com.sale.backend.entity.*;
import com.sale.backend.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin("*")
public class OrderController {

    @Autowired private OrderRepository orderRepository;
    @Autowired private CartItemRepository cartItemRepository;
    @Autowired private UserRepository userRepository;

    // ==========================================
    // 1. DÀNH CHO USER (KHÁCH HÀNG)
    // ==========================================

    /**
     * API Đặt hàng (Checkout)
     * Chuyển tất cả sản phẩm từ giỏ hàng sang bảng Orders
     */
    @PostMapping("/checkout")
    public ResponseEntity<?> checkout(@RequestBody Map<String, Object> payload) {
        try {
            Long userId = Long.valueOf(payload.get("userId").toString());
            String address = payload.get("address").toString();
            String phone = payload.get("phone").toString();

            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng!"));

            List<CartItem> cartItems = cartItemRepository.findByUserId(userId);
            if (cartItems.isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("message", "Giỏ hàng rỗng, không thể đặt hàng!"));
            }

            // Khởi tạo đơn hàng mới
            Order order = new Order();
            order.setUser(user);
            order.setAddress(address);
            order.setPhone(phone);
            order.setStatus("PENDING"); // Mặc định là Chờ xử lý
            order.setOrderDate(LocalDateTime.now());

            double total = 0;
            List<OrderItem> orderItems = new ArrayList<>();

            for (CartItem ci : cartItems) {
                OrderItem oi = new OrderItem();
                oi.setOrder(order);
                oi.setProduct(ci.getProduct());
                oi.setQuantity(ci.getQuantity());
                oi.setPrice(ci.getProduct().getPrice()); // Chốt giá tại thời điểm mua
                orderItems.add(oi);
                total += ci.getProduct().getPrice() * ci.getQuantity();
            }

            order.setTotalAmount(total);
            order.setItems(orderItems);

            // Lưu đơn hàng (Cascade ALL sẽ tự lưu cả OrderItems)
            orderRepository.save(order);

            // Xóa sạch giỏ hàng của User
            cartItemRepository.deleteAll(cartItems);

            return ResponseEntity.ok(Map.of("message", "Đặt hàng thành công!"));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(Map.of("message", "Lỗi: " + e.getMessage()));
        }
    }

    /**
     * API Xem lịch sử đơn hàng của User
     */
    @GetMapping("/user/{userId}")
    public List<OrderDTO> getMyOrders(@PathVariable Long userId) {
        return orderRepository.findAll().stream()
                .filter(order -> order.getUser().getId().equals(userId))
                .sorted((a, b) -> b.getId().compareTo(a.getId())) // Đơn mới nhất lên đầu
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    // ==========================================
    // 2. DÀNH CHO ADMIN (QUẢN TRỊ VIÊN)
    // ==========================================

    /**
     * Lấy toàn bộ danh sách đơn hàng để quản lý
     */
    @GetMapping("/admin/all")
    public List<OrderDTO> getAllOrders() {
        return orderRepository.findAll().stream()
                .sorted((a, b) -> b.getId().compareTo(a.getId()))
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    /**
     * Cập nhật trạng thái đơn hàng (Duyệt đơn, Giao hàng, Hủy)
     */
    @PutMapping("/admin/status/{id}")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestBody String status) {
        return orderRepository.findById(id).map(order -> {
            // Xử lý chuỗi JSON nếu axios gửi dư dấu ngoặc kép
            String cleanStatus = status.replace("\"", "").trim();
            order.setStatus(cleanStatus);
            orderRepository.save(order);
            return ResponseEntity.ok(Map.of("message", "Đã cập nhật trạng thái đơn hàng!"));
        }).orElse(ResponseEntity.notFound().build());
    }

    // ==========================================
    // 3. THỐNG KÊ DOANH THU (CHART DATA)
    // ==========================================

    /**
     * Doanh thu theo tuần (7 ngày gần nhất)
     */
    @GetMapping("/admin/revenue/weekly")
    public List<RevenueDTO> getWeeklyRevenue() {
        return orderRepository.getWeeklyRevenue().stream()
                .map(obj -> new RevenueDTO(obj[0].toString(), Double.valueOf(obj[1].toString())))
                .collect(Collectors.toList());
    }

    /**
     * Doanh thu theo tháng (Trong năm hiện tại)
     */
    @GetMapping("/admin/revenue/monthly")
    public List<RevenueDTO> getMonthlyRevenue() {
        return orderRepository.getMonthlyRevenue().stream()
                .map(obj -> new RevenueDTO(obj[0].toString(), Double.valueOf(obj[1].toString())))
                .collect(Collectors.toList());
    }

    // ==========================================
    // HÀM BỔ TRỢ (HELPER)
    // ==========================================

    private OrderDTO convertToDTO(Order order) {
        OrderDTO dto = new OrderDTO();
        dto.setId(order.getId());
        dto.setFullName(order.getUser().getFullName());
        dto.setPhone(order.getPhone());
        dto.setAddress(order.getAddress());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setStatus(order.getStatus());
        dto.setOrderDate(order.getOrderDate().toString());
        
        dto.setItems(order.getItems().stream().map(item -> {
            OrderItemDTO iDto = new OrderItemDTO();
            iDto.setId(item.getId());
            iDto.setProductId(item.getProduct().getId());
            iDto.setProductName(item.getProduct().getName());
            iDto.setPrice(item.getPrice());
            iDto.setQuantity(item.getQuantity());
            return iDto;
        }).collect(Collectors.toList()));
        
        return dto;
    }
}