package com.petfamily.repository;

import com.petfamily.models.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface OrderRepository extends JpaRepository<Order, String> {
    // Tổng doanh thu trong 1 tháng
    @Query(value = "SELECT IFNULL(SUM(od.price * od.quantity), 0) " +
            "FROM orders o " +
            "JOIN orderdetails od ON o.order_id = od.order_id " +
            "WHERE YEAR(o.order_date) = :year AND MONTH(o.order_date) = :month",
            nativeQuery = true)
    double getRevenueByMonth(@Param("year") int year, @Param("month") int month);


    // Số đơn hàng mới theo tháng
    @Query(value = "SELECT COUNT(*) FROM orders " +
            "WHERE YEAR(order_date) = :year AND MONTH(order_date) = :month",
            nativeQuery = true)
    Integer getOrdersCountByMonth(@Param("year") int year, @Param("month") int month);

    @Query(value = """
        SELECT o.order_id AS orderId,
               o.receivename AS customerName,
               o.receivephone AS customerPhone,
               SUM(od.price * od.quantity) AS totalAmount,
               CASE o.status
                   WHEN 0 THEN 'Chờ xác nhận'
                   WHEN 1 THEN 'Đang giao'
                   WHEN 2 THEN 'Hoàn thành'
                   WHEN 3 THEN 'Đã hủy'
                   ELSE 'Không xác định'
               END AS statusText,
               DATE_FORMAT(o.order_date, '%d/%m/%Y') AS orderDate
        FROM orders o
        JOIN orderdetails od ON o.order_id = od.order_id
        GROUP BY o.order_id, o.receivename, o.receivephone, o.status, o.order_date
        ORDER BY o.order_date DESC
        """,
            countQuery = """
        SELECT COUNT(DISTINCT o.order_id)
        FROM orders o
        JOIN orderdetails od ON o.order_id = od.order_id
        """,
            nativeQuery = true)
    Page<Object[]> findOrderSummaries(Pageable pageable);
}
