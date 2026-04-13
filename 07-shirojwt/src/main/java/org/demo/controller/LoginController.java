package org.demo.controller;

import io.jsonwebtoken.Claims;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.subject.Subject;
import org.demo.base.config.exception.BaseCoreException;
import org.demo.base.config.exception.BaseErrorCode;
import org.demo.base.config.jwt.JwtUtil;
import org.demo.base.config.jwt.TokenService;
import org.demo.base.mode.ResponseBean;
import org.demo.model.SysUser;
import org.demo.server.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/**
 *
 */
@RestController
public class LoginController {

	@Resource
	private JwtUtil jwtUtil;

	@Autowired
	private SysUserService sysUserService;

	@Autowired
	private TokenService tokenService;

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
		System.out.println("accessToken = " + accessToken);
		System.out.println("refreshToken = " + refreshToken);
		tokenService.saveUserToken(sysUser,accessToken,"");


		Map<String, Object> data = new HashMap<>();
		data.put("accessToken", accessToken);
		data.put("refreshToken", refreshToken);
		data.put("expireTime", jwtUtil.getExpireTime());

		return ResponseBean.success(data);
	}


	@GetMapping("/logout")
	public ResponseBean logout() {
		Subject subject = SecurityUtils.getSubject();
		Claims claims = (Claims) subject.getPrincipals().getPrimaryPrincipal();
		Long userId = Long.parseLong(claims.getSubject());
		ResponseBean<Object> responseBean = new ResponseBean<>();
		if (userId != null) {
			// 删除 Redis 中的 Token
			tokenService.deleteUserToken(userId,"");
			responseBean.setCode(200);
			responseBean.setMsg("退出成功");
		} else {
			responseBean.setCode(401);
			responseBean.setMsg("无效的 Token");
		}

		subject.logout();
		return responseBean;
	}

	/**
	 * 获取设备ID（从请求头或IP等生成）
	 */
	private String getDeviceId(HttpServletRequest request) {
		String userAgent = request.getHeader("User-Agent");
		String ip = request.getRemoteAddr();
		return UUID.nameUUIDFromBytes((userAgent + ip).getBytes()).toString();
	}


}