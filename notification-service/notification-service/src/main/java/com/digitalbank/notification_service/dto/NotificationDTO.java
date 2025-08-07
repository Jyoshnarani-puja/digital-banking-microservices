package com.digitalbank.notification_service.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class NotificationDTO {
	private Long userId;
	@NotBlank
	private String message;
	@NotBlank
	private String type;
	private Long id;
	private LocalDateTime createdAt;

}
