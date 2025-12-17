package com.sale.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RevenueDTO {
    private String label;  // Ví dụ: "18/12" hoặc "Tháng 12"
    private Double amount; // Tổng tiền doanh thu
}