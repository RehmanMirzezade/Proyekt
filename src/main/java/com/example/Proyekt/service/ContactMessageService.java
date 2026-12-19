package com.example.Proyekt.service;

import com.example.Proyekt.dto.ContactMessageRequestDto;
import com.example.Proyekt.dto.ContactMessageResponseDto;
import com.example.Proyekt.entity.ContactMessage;
import com.example.Proyekt.exception.ResourceNotFoundException;
import com.example.Proyekt.repository.ContactMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContactMessageService {

    private final ContactMessageRepository contactMessageRepository;

    public List<ContactMessageResponseDto> getAllMessages() {
        return contactMessageRepository.findAll()
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    public ContactMessageResponseDto getMessageById(Long id) {
        ContactMessage message = contactMessageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Əlaqə mesajı tapılmadı. ID: " + id));
        return toResponseDto(message);
    }

    @Transactional
    public ContactMessageResponseDto createMessage(ContactMessageRequestDto dto) {
        ContactMessage contactMessage = ContactMessage.builder()
                .fullName(dto.getFullName())
                .email(dto.getEmail())
                .subject(dto.getSubject())
                .message(dto.getMessage())
                .build();

        return toResponseDto(contactMessageRepository.save(contactMessage));
    }

    @Transactional
    public void deleteMessage(Long id) {
        if (!contactMessageRepository.existsById(id)) {
            throw new ResourceNotFoundException("Əlaqə mesajı tapılmadı. ID: " + id);
        }
        contactMessageRepository.deleteById(id);
    }

    private ContactMessageResponseDto toResponseDto(ContactMessage entity) {
        return ContactMessageResponseDto.builder()
                .id(entity.getId())
                .fullName(entity.getFullName())
                .email(entity.getEmail())
                .subject(entity.getSubject())
                .message(entity.getMessage())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}