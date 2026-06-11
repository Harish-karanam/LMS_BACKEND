package com.example.demo.controller;



import java.util.List;

import org.springframework.web.bind.annotation.*;

import lombok.RequiredArgsConstructor;

import com.example.demo.dto.response.NotificationResponseDto;

import com.example.demo.service.NotificationService;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService
            notificationService;
    @GetMapping
    public List<NotificationResponseDto> getAllNotifications() {

        return notificationService.getAllNotifications();
    }
    @PutMapping("/{id}/read")
    public void markAsRead(
            @PathVariable Long id) {

        notificationService.markAsRead(id);
    }

    @GetMapping("/user/{userId}")
    public List<NotificationResponseDto>
    getUserNotifications(
            @PathVariable Long userId) {

        return notificationService
                .getUserNotifications(userId);
    }
}