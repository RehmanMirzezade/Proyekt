package com.example.Proyekt.service;

import com.example.Proyekt.dto.OrderItemRequestDto;
import com.example.Proyekt.dto.OrderRequestDto;
import com.example.Proyekt.dto.OrderResponseDto;
import com.example.Proyekt.entity.Order;
import com.example.Proyekt.entity.OrderItem;
import com.example.Proyekt.entity.Product;
import com.example.Proyekt.exception.ResourceNotFoundException;
import com.example.Proyekt.repository.OrderRepository;
import com.example.Proyekt.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    @Transactional
    public OrderResponseDto createOrder(OrderRequestDto dto) {
        Order order = Order.builder()
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .stateId(dto.getStateId())
                .city(dto.getCity())
                .address(dto.getAddress())
                .zip(dto.getZip())
                .phone(dto.getPhone())
                .email(dto.getEmail())
                .agree(dto.isAgree())
                .cardNumber(dto.getCardNumber())
                .expirationMonth(dto.getExpirationMonth())
                .expirationYear(dto.getExpirationYear())
                .cardSecurityCode(dto.getCardSecurityCode())
                .createdAt(LocalDateTime.now())
                .build();

        for (OrderItemRequestDto itemDto : dto.getProducts()) {
            Product product = productRepository.findById(itemDto.getProductId())
                    .orElseThrow(() -> new ResourceNotFoundException("Məhsul tapılmadı. ID: " + itemDto.getProductId()));

            OrderItem item = OrderItem.builder()
                    .order(order)
                    .productId(product.getId())
                    .quantity(itemDto.getQuantity())
                    .ownerId(product.getOwnerId())
                    .unitPrice(product.getPrice())
                    .build();

            order.getItems().add(item);
        }

        Order saved = orderRepository.save(order);
        return toResponseDto(saved);
    }

    public List<OrderResponseDto> getOwnerSales(Long ownerId) {
        List<Order> orders = (ownerId != null)
                ? orderRepository.findOrdersByOwnerId(ownerId)
                : orderRepository.findAll();

        return orders.stream()
                .map(this::toResponseDto)
                .toList();
    }

    public List<OrderResponseDto> getCustomerOrders(String email) {
        List<Order> orders = (email != null && !email.isBlank())
                ? orderRepository.findByEmailIgnoreCaseOrderByCreatedAtDesc(email)
                : orderRepository.findAll();

        return orders.stream()
                .map(this::toResponseDto)
                .toList();
    }

    private OrderResponseDto toResponseDto(Order order) {
        List<OrderResponseDto.OrderItemResponseDto> itemDtos = order.getItems()
                .stream()
                .map(i -> OrderResponseDto.OrderItemResponseDto.builder()
                        .productId(i.getProductId())
                        .quantity(i.getQuantity())
                        .ownerId(i.getOwnerId())
                        .unitPrice(i.getUnitPrice())
                        .build())
                .toList();

        BigDecimal total = order.getItems()
                .stream()
                .map(i -> (i.getUnitPrice() != null ? i.getUnitPrice() : BigDecimal.ZERO)
                        .multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return OrderResponseDto.builder()
                .id(order.getId())
                .firstName(order.getFirstName())
                .lastName(order.getLastName())
                .stateId(order.getStateId())
                .city(order.getCity())
                .address(order.getAddress())
                .zip(order.getZip())
                .phone(order.getPhone())
                .email(order.getEmail())
                .agree(order.isAgree())
                .createdAt(order.getCreatedAt())
                .totalAmount(total)
                .items(itemDtos)
                .build();
    }
}