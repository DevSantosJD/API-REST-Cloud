package com.example.API_REST_CLOUD.service;

import com.example.API_REST_CLOUD.domain.model.User;

public interface UserService {

    User findById(Long id);

    User create(User userToCreate);
}