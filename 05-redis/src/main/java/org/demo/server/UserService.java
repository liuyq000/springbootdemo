package org.demo.server;

import org.demo.model.User;

public interface UserService {
    /**
     * 根据用户名查找用户
     */
    User findByUsername(String username);

    /**
     * 用户登录验证
     *
     * @param username 用户名
     * @param password 密码
     * @return 验证通过返回用户信息，否则返回null
     */
    User login(String username, String password);

}