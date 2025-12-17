package com.sale.backend.dto;

import lombok.Data;
import java.util.List;

@Data
public class OrderDTO {
    private Long id;
    private String fullName;
    private String phone;
    private String address;
    private Double totalAmount;
    private String status;
    private String orderDate;
    private List<OrderItemDTO> items;
}