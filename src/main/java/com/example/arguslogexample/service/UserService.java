package com.example.arguslogexample.service;

import com.example.arguslogexample.entity.User;

import java.util.List;
import java.util.Map;

/**
 * @author chenenwei
 */
public interface UserService {

    User getUserById (Long id);

    List<User> listUsers (Map<String, Object> param);
}
