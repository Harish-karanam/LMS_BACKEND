package com.example.demo.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import lombok.RequiredArgsConstructor;

import com.example.demo.dto.response.NotificationResponseDto;
import com.example.demo.entity.Notification;
import com.example.demo.entity.User;
import com.example.demo.enums.NotificationStatus;
import com.example.demo.enums.NotificationType;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.mapper.NotificationMapper;
import com.example.demo.repository.NotificationRepository;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;

    private final NotificationMapper notificationMapper;
     
    
    public List<NotificationResponseDto> getAllNotifications() {

        return notificationRepository.findAll()
                .stream()
                .map(notificationMapper::toResponseDto)
                .toList();
    }
    public List<NotificationResponseDto> getUserNotifications(
            Long userId) {

        return notificationRepository.findByUserId(userId)
                .stream()
                .map(notificationMapper::toResponseDto)
                .toList();
    }

    public void createNotification(User user, String message) {

        Notification notification = new Notification();

        notification.setUser(user);
        notification.setMessage(message);
        
        
        
        notificationRepository.save(notification);
    }
    public void markAsRead(Long id) {

        Notification notification =
                notificationRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Notification not found"
                                ));

        notification.setStatus(
                NotificationStatus.READ
        );

        notificationRepository.save(notification);
    }
}