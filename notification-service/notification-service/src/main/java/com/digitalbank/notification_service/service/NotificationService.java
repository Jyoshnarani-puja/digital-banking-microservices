package com.digitalbank.notification_service.service;

import java.util.List;

import com.digitalbank.notification_service.dto.NotificationDTO;

public interface NotificationService {
	NotificationDTO sendNotification(NotificationDTO dto);
	List<NotificationDTO> getUserNotifications(Long userId);
}
