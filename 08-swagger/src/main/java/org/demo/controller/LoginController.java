package org.demo.controller;

import org.apache.shiro.SecurityUtils;
import org.apache.shiro.subject.Subject;
import org.demo.base.config.exception.BaseCoreException;
import org.demo.base.config.exception.BaseErrorCode;
import org.demo.base.config.shiro.JwtUtil;
import org.demo.base.mode.ResponseBean;
import org.demo.entity.SysUser;
import org.demo.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;

/**
 *
 */
@RestController
public class LoginController {

	@Autowired
	private JwtUtil jwtUtil = new JwtUtil();

	@Autowired
	private  SysUserService sysUserService;

	@Autowired
	private RedisTemplate redisTemplate;

	@PostMapping("/sublogin")
	public ResponseBean sublogin(String loginname ,String password) {
		// 1. 验证用户名密码（不经过Shiro，避免创建Session）
		SysUser sysUser = sysUserService.getUserByName(loginname);

		if (sysUser == null) {
			throw new BaseCoreException(BaseErrorCode.RANDOM_ERROR, "用户名或密码错误，请重新输入");
		} else if ("1".equals(sysUser.getIsDel())) {
			throw new BaseCoreException(BaseErrorCode.RANDOM_ERROR, "用户已被删除");
		}

		if (!password.equals(sysUser.getUserPassword())) {
			throw new BaseCoreException(BaseErrorCode.RANDOM_ERROR, "用户名或密码错误，请重新输入");
		}

		// 3. 生成Token
		String accessToken = jwtUtil.generateAccessToken(sysUser.getUserId().toString());
		String refreshToken = jwtUtil.generateRefreshToken(sysUser.getUserId().toString());
		System.out.println("accessToken = " + accessToken); //accessToken = eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiIyIiwicGVybXMiOlsiL2xvZ2luIiwiL2dldFVzZXJzIiwiL2dldFJvbGVzIl0sInR5cGUiOiJhY2Nlc3MiLCJqdGkiOiJjNDE1YTRhZS0xZjc2LTRmMTYtYjZlNi1hY2IyZWVjOTI2NTQiLCJpYXQiOjE3NzQ2MTUzODUsImV4cCI6MTc3NDYxNzE4NX0.oO3mbxKc4f1NAl4pbpnYA2S5ZKTTLqEzGB0C4Rv3nug
		System.out.println("refreshToken = " + refreshToken);

		redisTemplate.opsForValue().set(sysUser.getUserId().toString(), accessToken);


		Map<String, Object> data = new HashMap<>();
		data.put("accessToken", accessToken);
		data.put("refreshToken", refreshToken);
		data.put("expireTime", jwtUtil.getExpireTime());

		return ResponseBean.success(data);
	}


	@GetMapping("/logout")
	public String logout() {
		Subject subject = SecurityUtils.getSubject();
		subject.logout();
		return "index";
	}



}