package com.digitalbank.user_service.service;

import java.util.Optional;

import com.digitalbank.user_service.model.User;

public interface UserService {
	User registerUser(User user);
	Optional<User> getUserByUserName(String username);
	Optional<User> getUserById(Long id);

}
