package com.digitalbank.notification_service.cntroller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.digitalbank.notification_service.dto.NotificationDTO;
import com.digitalbank.notification_service.service.NotificationService;
@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
	@Autowired
	private NotificationService notificationService;
	@PostMapping
	public NotificationDTO sendNotification(@RequestBody NotificationDTO dto) {
		return notificationService.sendNotification(dto);
		
	}
	@GetMapping("/user/{userId}")
	public List< NotificationDTO> getUserNotifications(@PathVariable Long userId) {
		return notificationService.getUserNotifications(userId);
		
	}

}
