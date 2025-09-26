package com.petfamily.services;

import com.petfamily.repository.OrderRepository;
import com.petfamily.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.YearMonth;
import java.util.HashMap;
import java.util.Map;

@Service
public class DashboardService {
    @Autowired
    private OrderRepository orderRepository;

    public Map<String, Object> getDashboardData() {
        Map<String, Object> result = new HashMap<>();

        YearMonth current = YearMonth.now();
        int year = current.getYear();
        int month = current.getMonthValue();

        // Doanh thu
        Double revenueThisMonth = orderRepository.getRevenueByMonth(year, month);
        Double revenueLastMonth = orderRepository.getRevenueByMonth(
                (month - 1 <= 0 ? year - 1 : year),
                (month - 1 <= 0 ? 12 : month - 1)
        );
        double revenueGrowth = (revenueLastMonth != null && revenueLastMonth > 0)
                ? (revenueThisMonth - revenueLastMonth) / revenueLastMonth * 100
                : 100;

        // Đơn hàng
        Integer ordersThisMonth = orderRepository.getOrdersCountByMonth(year, month);
        Integer ordersLastMonth = orderRepository.getOrdersCountByMonth(
                (month - 1 <= 0 ? year - 1 : year),
                (month - 1 <= 0 ? 12 : month - 1)
        );
        double ordersGrowth = (ordersLastMonth != null && ordersLastMonth > 0)
                ? (ordersThisMonth - ordersLastMonth) / (double) ordersLastMonth * 100
                : 100;

        result.put("revenue", revenueThisMonth);
        result.put("revenueGrowth", revenueGrowth);

        result.put("orders", ordersThisMonth);
        result.put("ordersGrowth", ordersGrowth);

        return result;
    }
}
