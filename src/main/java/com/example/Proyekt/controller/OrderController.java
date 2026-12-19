package com.example.Proyekt.controller;

import com.example.Proyekt.dto.OrderRequestDto;
import com.example.Proyekt.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<?> createOrder(@Valid @RequestBody OrderRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.createOrder(dto));
    }

    @GetMapping("/owner-sales")
    public ResponseEntity<List<?>> getOwnerSales(@RequestParam(required = false) Long ownerId) {
        return ResponseEntity.ok(orderService.getOwnerSales(ownerId));
    }

    @GetMapping("/by-customer-orders")
    public ResponseEntity<List<?>> getCustomerOrders(@RequestParam(required = false) String email) {
        return ResponseEntity.ok(orderService.getCustomerOrders(email));
    }
}