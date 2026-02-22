package com.fullstack.service;

import com.fullstack.exception.UserException;
import com.fullstack.model.User;
import java.util.List;

public interface UserService {

    User getUserFromJwtToken(String token) throws Exception, UserException;
    User getCurrentUser() throws UserException;
    User getUserByEmail(String email) throws UserException;
    User getUserById(Long id) throws Exception;
    List<User> getAllUser();
}
