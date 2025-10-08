package com.demo.import_and_export.service;

import com.demo.import_and_export.entity.User;


import java.util.List;

public interface UserService {
    void importUsers(List<User> users);
    List<User> exportUsers();
}