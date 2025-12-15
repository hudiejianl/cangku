package com.shujuku.cangku.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.shujuku.cangku.dto.LoginDTO;
import com.shujuku.cangku.dto.RegisterDTO;
import com.shujuku.cangku.entity.User;
import com.shujuku.cangku.vo.LoginVO;

/**
 * 用户Service接口
 */
public interface UserService extends IService<User> {

    /**
     * 用户注册
     *
     * @param registerDTO 注册信息
     * @return 注册结果
     */
    User register(RegisterDTO registerDTO);

    /**
     * 用户登录
     *
     * @param loginDTO 登录信息
     * @return 登录结果（包含token）
     */
    LoginVO login(LoginDTO loginDTO);

    /**
     * 用户登出
     *
     */
    void logout();

    /**
     * 根据token获取当前用户信息
     *
     * @return 用户信息
     */
    User getUserInfo();

    /**
     * 修改密码
     ** @param oldPassword     原密码
     * @param newPassword     新密码
     */
    void changePassword( String oldPassword, String newPassword);
}
