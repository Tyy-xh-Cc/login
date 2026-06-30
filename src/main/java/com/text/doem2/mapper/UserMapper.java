// UserMapper.java
package com.text.doem2.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import com.text.doem2.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}