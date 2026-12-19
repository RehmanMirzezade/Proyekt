package com.example.Proyekt.service;

import com.example.Proyekt.dto.LocationResponseDto;
import com.example.Proyekt.entity.Location;
import com.example.Proyekt.repository.LocationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LocationService {

    private final LocationRepository locationRepository;

    public List<LocationResponseDto> getAllLocations() {
        return locationRepository.findAll()
                .stream()
                .map(this::toDto)
                .toList();
    }

    public LocationResponseDto getLocationById(Long id) {
        Location location = locationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Location tapılmadı. ID: " + id));
        return toDto(location);
    }

    public LocationResponseDto createLocation(LocationResponseDto dto) {
        Location saved = locationRepository.save(
                Location.builder()
                        .name(dto.getName())
                        .build()
        );
        return toDto(saved);
    }

    private LocationResponseDto toDto(Location location) {
        return LocationResponseDto.builder()
                .id(location.getId())
                .name(location.getName())
                .build();
    }
}