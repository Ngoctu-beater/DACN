package com.petfamily.controller.admin;

import com.petfamily.repository.OrderRepository;
import com.petfamily.services.DashboardService;
import com.petfamily.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping(value = "pets/admin")

public class DashboardController {
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private DashboardService dashboardService;

    @GetMapping("dashboard")
    public String dashboard(Model model,
                            @RequestParam(defaultValue = "0") int page,
                            @RequestParam(defaultValue = "5") int size) {
        Map<String, Object> data = dashboardService.getDashboardData();

        Pageable pageable = PageRequest.of(page, size);
        Page<Object[]> orderPage = orderRepository.findOrderSummaries(pageable);

        model.addAttribute("dashboard", data);
        model.addAttribute("orders", orderPage);

        return "pets/admin/dashboard";
    }
}
