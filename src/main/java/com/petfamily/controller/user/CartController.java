package com.petfamily.controller.user;

import com.petfamily.DTO.Item;

import com.petfamily.services.CartService;
import com.petfamily.services.OrderService;
import com.petfamily.services.PetService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
@RequestMapping(value = "pets/user")

public class CartController {
    @Autowired
    private CartService cartService;

    @Autowired
    private PetService petService;

    @Autowired
    private OrderService orderService;

    // Xem giỏ hàng
    @GetMapping("/cart")
    public String showcart(Model model, HttpSession session) {
        List<Item> items = (List<Item>) session.getAttribute("cartitems");
        if (items == null) items = new ArrayList<>();
        model.addAttribute("cartitems", items);

        Double total = items.stream().mapToDouble(Item::getTotal).sum();
        model.addAttribute("totalCart", total);

        return "/pets/user/cart";
    }

    // Thêm sp vào giỏ hàng
    @PostMapping("/addcart")
    public String addcart(Integer petId, int quantity, Model model, HttpSession session) {
        List<Item> items = new ArrayList<>();

        if(session.getAttribute("cartitems") != null) {
            items = (List<Item>)session.getAttribute("cartitems");
        }

        items = cartService.addCart(petService.getById(petId), quantity, items);
        session.setAttribute("cartitems", items);
        model.addAttribute("cartitems", items);

        Double total = items.stream().mapToDouble(Item::getTotal).sum();
        model.addAttribute("totalCart", total);
        return "/pets/user/cart";
    }

    // Cập nhật số lượng
    @PostMapping("/updatecart")
    @ResponseBody
    public void updateCart(@RequestBody Map<String, Object> payload, HttpSession session) {
        Integer petId = Integer.parseInt(payload.get("petId").toString());
        Integer quantity = Integer.parseInt(payload.get("quantity").toString());
        List<Item> items = (List<Item>) session.getAttribute("cartitems");
        cartService.updateCart(items, petId, quantity);
        session.setAttribute("cartitems", items);
    }

    // Xóa sp khỏi giỏ hàng
    @DeleteMapping("/removecart")
    @ResponseBody
    public void removeCart(@RequestBody Map<String, Object> payload, HttpSession session) {
        Integer petId = Integer.parseInt(payload.get("petId").toString());
        List<Item> items = (List<Item>) session.getAttribute("cartitems");
        cartService.removeFromCart(items, petId);
        session.setAttribute("cartitems", items);
    }

    @PostMapping("/checkout")
    @ResponseBody
    public Map<String, Object> checkout(@RequestBody List<Item> selectedItems,
                                        HttpSession session) {
        session.setAttribute("checkoutItems", selectedItems);

        int total = selectedItems.stream()
                .mapToInt(i -> (int) i.getTotal())
                .sum();

        Map<String, Object> res = new HashMap<>();
        res.put("ok", true);
        res.put("redirect", "/pets/user/pay"); // FE sẽ redirect sang trang thanh toán
        res.put("total", total);
        return res;
    }

    @GetMapping("/pay")
    public String payPage(HttpSession session, Model model) {
        List<Item> checkoutItems = (List<Item>) session.getAttribute("checkoutItems");

        int total = checkoutItems.stream().mapToInt(i -> (int) i.getTotal()).sum();
        model.addAttribute("checkoutItems", checkoutItems);
        model.addAttribute("total", total);
        return "pets/user/pay";
    }

    @PostMapping("/order")
    public String placeOrder(@RequestParam String receiveName,
                             @RequestParam String receiveAddress,
                             @RequestParam String receivePhone,
                             @RequestParam(required = false) String note,
                             HttpSession session) {
        List<Item> items = (List<Item>) session.getAttribute("checkoutItems");
        Integer userId = (Integer) session.getAttribute("userId");

        orderService.saveOrder(items, userId, receiveName, receiveAddress, receivePhone, note);

        // Xóa giỏ hàng và checkoutItems
        session.removeAttribute("cartitems");
        session.removeAttribute("checkoutItems");

        return "pets/user/checkout-success";
    }
}
