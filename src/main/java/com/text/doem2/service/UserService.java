// UserService.java
package com.text.doem2.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.text.doem2.dto.LoginDTO;
import com.text.doem2.dto.RegisterDTO;
import com.text.doem2.entity.User;


public interface UserService extends IService<User> {
    User register(RegisterDTO registerDTO);
    String login(LoginDTO loginDTO);
    User getUserInfo(Long userId);
}

