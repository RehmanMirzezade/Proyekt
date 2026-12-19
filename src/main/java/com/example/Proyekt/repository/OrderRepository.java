package com.example.Proyekt.repository;

import com.example.Proyekt.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByEmailIgnoreCaseOrderByCreatedAtDesc(String email);

    @Query("SELECT DISTINCT o FROM Order o JOIN o.items i WHERE i.ownerId = :ownerId ORDER BY o.createdAt DESC")
    List<Order> findOrdersByOwnerId(@Param("ownerId") Long ownerId);
}