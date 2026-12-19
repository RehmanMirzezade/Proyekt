package com.example.Proyekt.service;

import com.example.Proyekt.dto.CartItemRequestDto;
import com.example.Proyekt.dto.CartItemResponseDto;
import com.example.Proyekt.entity.CartItem;
import com.example.Proyekt.entity.Product;
import com.example.Proyekt.entity.User;
import com.example.Proyekt.exception.BadRequestException;
import com.example.Proyekt.exception.ResourceNotFoundException;
import com.example.Proyekt.repository.CartItemRepository;
import com.example.Proyekt.repository.ProductRepository;
import com.example.Proyekt.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CartItemService {

    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public List<CartItemResponseDto> getCartByUserId(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("İstifadəçi tapılmadı. ID: " + userId);
        }

        return cartItemRepository.findByUserId(userId)
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Transactional
    public CartItemResponseDto addToCart(CartItemRequestDto dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("İstifadəçi tapılmadı. ID: " + dto.getUserId()));

        Product product = productRepository.findById(dto.getProductId())
                .orElseThrow(() -> new ResourceNotFoundException("Məhsul tapılmadı. ID: " + dto.getProductId()));

        CartItem existingItem = cartItemRepository
                .findByUserIdAndProductId(user.getId(), product.getId())
                .orElse(null);

        int newQuantity = (existingItem != null ? existingItem.getQuantity() : 0) + dto.getQuantity();

        if (product.getStock() < newQuantity) {
            throw new BadRequestException("Kifayət qədər stok yoxdur. Mövcud stok: " + product.getStock());
        }

        CartItem itemToSave;
        if (existingItem != null) {
            existingItem.setQuantity(newQuantity);
            itemToSave = existingItem;
        } else {
            itemToSave = CartItem.builder()
                    .user(user)
                    .product(product)
                    .quantity(dto.getQuantity())
                    .build();
        }

        return toResponseDto(cartItemRepository.save(itemToSave));
    }

    @Transactional
    public CartItemResponseDto updateQuantity(Long cartItemId, Integer quantity) {
        if (quantity == null || quantity < 1) {
            throw new BadRequestException("Miqdar ən azı 1 olmalıdır");
        }

        CartItem item = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new ResourceNotFoundException("Səbət elementi tapılmadı. ID: " + cartItemId));

        if (item.getProduct().getStock() < quantity) {
            throw new BadRequestException("Kifayət qədər stok yoxdur. Mövcud stok: " + item.getProduct().getStock());
        }

        item.setQuantity(quantity);
        return toResponseDto(cartItemRepository.save(item));
    }

    @Transactional
    public void removeCartItem(Long cartItemId) {
        if (!cartItemRepository.existsById(cartItemId)) {
            throw new ResourceNotFoundException("Səbət elementi tapılmadı. ID: " + cartItemId);
        }
        cartItemRepository.deleteById(cartItemId);
    }

    private CartItemResponseDto toResponseDto(CartItem item) {
        BigDecimal unitPrice = item.getProduct().getPrice();
        BigDecimal subTotal = unitPrice.multiply(BigDecimal.valueOf(item.getQuantity()));

        return CartItemResponseDto.builder()
                .id(item.getId())
                .userId(item.getUser().getId())
                .productId(item.getProduct().getId())
                .productName(item.getProduct().getName())
                .unitPrice(unitPrice)
                .quantity(item.getQuantity())
                .subTotal(subTotal)
                .build();
    }
}