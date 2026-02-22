package com.fullstack.service;

import com.fullstack.exception.UserException;
import com.fullstack.payload.dto.UserDto;
import com.fullstack.payload.response.AuthResponse;

public interface AuthService {

    AuthResponse signup(UserDto userDto) throws UserException;
    AuthResponse login(UserDto userDto) throws  UserException;


}
