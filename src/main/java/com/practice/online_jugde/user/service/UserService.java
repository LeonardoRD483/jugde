package com.practice.online_jugde.user.service;


import com.practice.online_jugde.user.dto.UserRequest;
import com.practice.online_jugde.user.dto.UserResponse;

import java.util.List;

public interface UserService {

    UserResponse create(UserRequest request);

    List<UserResponse> findAll();

    UserResponse findById(Long id);

    void delete(Long id);
}
