package com.digitalbank.notification_service.service;

import org.springframework.context.ApplicationEvent;


import com.digitalbank.notification_service.entity.Notification;

import lombok.Getter;
@Getter
public class NotificationEvent extends ApplicationEvent {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private final Notification notification;

	public NotificationEvent(Object source, Notification notification) {
		super(source);
		this.notification = notification;
	}
	
}
