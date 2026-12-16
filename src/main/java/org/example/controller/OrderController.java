package org.example.controller;

import org.example.model.Order;
import org.example.model.OrderItem;
import org.example.service.OrderService;
import org.example.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    @Autowired
    private OrderService orderService;
    
    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public Order createOrder(@RequestBody Map<String ,String> request){
        String userId = request.get("userId");
        return orderService.createOrder(userId);
    }
    
    @GetMapping("/{orderId}")
    public Order getOrder(@PathVariable String orderId){
        return orderService.getOrderById(orderId);
    }
    
    @GetMapping("/{orderId}/items")
    public List<OrderItem> getOrderItems(@PathVariable String orderId){
        return orderService.getOrderItems(orderId);
    }
    
    @PostMapping("/{orderId}/payment")
    public PaymentService.PaymentResponse initiatePayment(@PathVariable String orderId) {
        Order order = orderService.getOrderById(orderId);
        try {
            return paymentService.createPaymentOrder(order);
        } catch (Exception e) {
            throw new RuntimeException("Failed to create payment order: " + e.getMessage());
        }
    }
}
