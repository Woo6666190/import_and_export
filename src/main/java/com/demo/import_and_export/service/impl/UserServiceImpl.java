package com.demo.import_and_export.service.impl;

import com.demo.import_and_export.entity.User;
import com.demo.import_and_export.mapper.UserMapper;
import com.demo.import_and_export.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserMapper userMapper;

    @Override
    public void importUsers(List<User> users) {
        userMapper.insertBatch(users);
    }

    @Override
    public List<User> exportUsers() {
        return userMapper.selectAll();
    }
}
