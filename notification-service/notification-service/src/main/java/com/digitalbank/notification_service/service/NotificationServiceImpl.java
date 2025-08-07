package com.digitalbank.notification_service.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import com.digitalbank.notification_service.dto.NotificationDTO;
import com.digitalbank.notification_service.entity.Notification;
import com.digitalbank.notification_service.exception.NotificationNotFoundException;
import com.digitalbank.notification_service.repository.NotificationRepository;
@Service
public class NotificationServiceImpl implements NotificationService{
	@Autowired
	private NotificationRepository notificationRepository;
	@Autowired
	private ApplicationEventPublisher eventPublisher;
 

	@Override
	public NotificationDTO sendNotification(NotificationDTO dto) {
	    if (dto.getUserId() == null || dto.getMessage() == null) {
	        throw new IllegalArgumentException("UserId and message must not be null.");
	    }
	    Notification notification = new Notification();
	    notification.setUserId(dto.getUserId());
	    notification.setMessage(dto.getMessage());
	    notification.setType(dto.getType());
	    notification.setCreatedAt(LocalDateTime.now());

	    Notification saved = notificationRepository.save(notification);

	    NotificationEvent event = new NotificationEvent(this, saved);
	    eventPublisher.publishEvent(event);

	    return toDTO(saved);
	}


	private NotificationDTO toDTO(Notification notification) {
		// TODO Auto-generated method stub
		return new NotificationDTO(
				notification.getId(),notification.getType(),notification.getMessage(),notification.getUserId(),notification.getCreatedAt());
	}

	@Override
	@Cacheable(value = "notifications", key = "#userId")
	public List<NotificationDTO> getUserNotifications(Long userId) {
		// TODO Auto-generated method stub
		List<Notification> list = notificationRepository.findByUserId(userId);
		if (list.isEmpty()) {
			throw new NotificationNotFoundException("No notifications for user:" + userId);
			
		}
		return list.stream().map(this::toDTO).collect(Collectors.toList());
	}

}