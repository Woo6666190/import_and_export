package com.demo.import_and_export.mapper;

import com.demo.import_and_export.entity.User;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface UserMapper {
    void insertBatch(List<User> list);
    List<User> selectAll();
}