package com.shujuku.cangku.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shujuku.cangku.context.BaseContext;
import com.shujuku.cangku.dto.LoginDTO;
import com.shujuku.cangku.dto.RegisterDTO;
import com.shujuku.cangku.entity.User;
import com.shujuku.cangku.mapper.UserMapper;
import com.shujuku.cangku.service.UserService;
import com.shujuku.cangku.util.JwtUtil;
import com.shujuku.cangku.vo.LoginVO;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * 用户Service实现类
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    @Override
    public User register(RegisterDTO registerDTO) {
        // 1. 验证用户名是否已存在
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", registerDTO.getUsername());
        if (baseMapper.selectCount(wrapper) > 0) {
            throw new RuntimeException("用户名已存在");
        }

        // 3. 创建用户
        User user = new User();
        user.setUsername(registerDTO.getUsername());
        user.setPassword(passwordEncoder.encode(registerDTO.getPassword()));
        user.setRealName(registerDTO.getRealName());
        user.setPhone(registerDTO.getPhone());
        user.setEmail(registerDTO.getEmail());
        user.setRole(registerDTO.getRole() != null ? registerDTO.getRole() : "user");
        user.setStatus(1);
        user.setCreateTime(LocalDateTime.now());
        user.setUpdateTime(LocalDateTime.now());

        baseMapper.insert(user);
        return user;
    }

    @Override
    public LoginVO login(LoginDTO loginDTO) {
        // 1. 查询用户
        QueryWrapper<User> wrapper = new QueryWrapper<>();
        wrapper.eq("username", loginDTO.getUsername());
        User user = baseMapper.selectOne(wrapper);

        if (user == null) {
            throw new RuntimeException("用户名或密码错误");
        }

        // 2. 验证密码
        if (!passwordEncoder.matches(loginDTO.getPassword(), user.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }

        // 3. 生成token
        String token = jwtUtil.generateToken(user.getId(), user.getUsername());

        // 4. 构造返回对象
        LoginVO loginVO = new LoginVO();
        loginVO.setUserId(user.getId());
        loginVO.setUsername(user.getUsername());
        loginVO.setRealName(user.getRealName());
        loginVO.setRole(user.getRole());
        loginVO.setToken(token);
        loginVO.setTokenExpire(LocalDateTime.now().plusDays(1));

        return loginVO;
    }

    @Override
    public void logout() {
        // 简单实现：实际项目中应该将token加入黑名单

    }

    @Override
    public User getUserInfo() {
        Long userId = BaseContext.getCurrentId();
        User user = baseMapper.selectById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }
        // 清空密码
        user.setPassword(null);
        return user;
    }

    @Override
    public void changePassword(String oldPassword, String newPassword) {
        // 1. 验证新密码
        // 2. 获取用户
        Long userId = BaseContext.getCurrentId();
        User user = baseMapper.selectById(userId);
        if (user == null) {
            throw new RuntimeException("用户不存在");
        }

        // 3. 验证原密码
        if (!passwordEncoder.matches(oldPassword, user.getPassword())) {
            throw new RuntimeException("原密码错误");
        }

        // 4. 更新密码
        user.setPassword(passwordEncoder.encode(newPassword));
        user.setUpdateTime(LocalDateTime.now());
        baseMapper.updateById(user);
    }
}
