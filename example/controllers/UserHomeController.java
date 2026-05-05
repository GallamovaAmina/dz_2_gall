package org.example.controllers;

import org.example.dto.AjaxDto;
import org.example.dto.OrderForm;
import org.example.services.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserHomeController {

    @Autowired
    private OrderService orderService;

    // Страница для всех авторизованных пользователей (allRoles)
    @GetMapping("/home")
    public String homePage(Model model) {
        model.addAttribute("orderForm", new OrderForm());
        return "user_home.ftlh";
    }

    // GET запрос для всех ролей
    @GetMapping("/api/user-info")
    @ResponseBody
    public ResponseEntity<String> getUserInfo() {
        return ResponseEntity.ok("This is a GET endpoint accessible by all authenticated users");
    }

    // POST запрос для всех ролей - создание заказа
    @PostMapping("/api/orders")
    @ResponseBody
    public ResponseEntity<?> createOrder(@RequestBody OrderForm orderForm) {
        try {
            return ResponseEntity.ok(orderService.createOrder(orderForm));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error: " + e.getMessage());
        }
    }

    // Пример AJAX запроса с CSRF
    @GetMapping("/ajax-page")
    public String getAjaxPage() {
        return "ajax_page";
    }

    @PostMapping("/api/process-ajax")
    @ResponseBody
    public ResponseEntity<AjaxDto> processAjax(@RequestBody AjaxDto dto) {
        System.out.println("Received: " + dto);
        dto.setData("Processed: " + dto.getData());
        return ResponseEntity.ok(dto);
    }
}