package com.example.Proyekt.repository;

import com.example.Proyekt.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LocationRepository extends JpaRepository<Location, Long> {
}