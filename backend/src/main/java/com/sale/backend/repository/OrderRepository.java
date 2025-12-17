package com.sale.backend.repository;

import com.sale.backend.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    // Thống kê doanh thu 7 ngày gần nhất dựa trên các đơn đã giao thành công (DELIVERED)
    @Query(value = "SELECT DATE_FORMAT(order_date, '%d/%m') as label, SUM(total_amount) as amount " +
                   "FROM orders " +
                   "WHERE status = 'DELIVERED' " +
                   "AND order_date >= DATE_SUB(NOW(), INTERVAL 7 DAY) " +
                   "GROUP BY label " +
                   "ORDER BY MIN(order_date) ASC", nativeQuery = true)
    List<Object[]> getWeeklyRevenue();

    // Thống kê doanh thu theo các tháng trong năm hiện tại
    @Query(value = "SELECT DATE_FORMAT(order_date, 'Tháng %m') as label, SUM(total_amount) as amount " +
                   "FROM orders " +
                   "WHERE status = 'DELIVERED' " +
                   "AND YEAR(order_date) = YEAR(NOW()) " +
                   "GROUP BY label " +
                   "ORDER BY MIN(order_date) ASC", nativeQuery = true)
    List<Object[]> getMonthlyRevenue();
}