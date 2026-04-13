package org.demo.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.apache.shiro.SecurityUtils;
import org.apache.shiro.authc.AuthenticationException;
import org.apache.shiro.authc.UsernamePasswordToken;
import org.apache.shiro.authz.annotation.RequiresPermissions;
import org.apache.shiro.authz.annotation.RequiresRoles;
import org.apache.shiro.subject.Subject;
import org.demo.base.config.exception.BaseCoreException;
import org.demo.base.config.exception.BaseErrorCode;
import org.demo.base.mode.ResString;
import org.demo.mapper.*;
import org.demo.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class HelloController {

	@Autowired
	private SysUserMapper sysUserMapper;
	@Autowired
	private SysRoleMapper sysRoleMapper;
	@Autowired
	private SysResourcesMapper sysResourcesMapper;
	@Autowired
	private SysUserRoleMapper sysUserRoleMapper;
	@Autowired
	private SysRoleResMapper sysRoleResMapper;


	@RequiresRoles("1")
    @RequestMapping("/getUsers")
	public List<SysUser> getUsers() {
		QueryWrapper<SysUser> wrapper = new QueryWrapper<>();
		return sysUserMapper.selectList(wrapper);
	}

	@RequiresPermissions("/getRoles")
	@RequestMapping("/getRoles")
	public List<SysRole> getRoles() {
		QueryWrapper<SysRole> wrapper = new QueryWrapper<>();
		return sysRoleMapper.selectList(wrapper);
	}


	@RequestMapping("/getRes")
	public List<SysResources> getRes() {
		QueryWrapper<SysResources> wrapper = new QueryWrapper<>();
		return sysResourcesMapper.selectList(wrapper);
	}

	@RequestMapping("/getUseRoles")
	public List<SysUserRole> getuseroles() {
		QueryWrapper<SysUserRole> wrapper = new QueryWrapper<>();
		return sysUserRoleMapper.selectList(wrapper);
	}

	@RequestMapping("/getRoleRes")
	public List<SysRoleRes> getRoleRes() {
		QueryWrapper<SysRoleRes> wrapper = new QueryWrapper<>();
		return sysRoleResMapper.selectList(wrapper);
	}

	@RequestMapping("/test-auth")
	public ResString testAuth() {
		Subject subject = SecurityUtils.getSubject();
		return new ResString("Authenticated: " + subject.isAuthenticated() +
				", Roles: " + ((SysUser) subject.getPrincipal()).getLoginName() +
				", Permissions: " + ((SysUser) subject.getPrincipal()).getUserName());
	}

	@RequestMapping("/test-login")
	public String testLogin() {
		try {
			UsernamePasswordToken token = new UsernamePasswordToken("test", "test");
			SecurityUtils.getSubject().login(token);
			return "Login success!";
		} catch (AuthenticationException e) {
			return "Login failed: " + e.getMessage();
		}
	}

	@RequestMapping("/terror")
	public String terror() {
		throw new BaseCoreException(BaseErrorCode.ERROR_CODE_AL_0000,"资源","2");
	}


	@RequestMapping("/test")
	public ResString test() {

//		return new ResString("123");
		return null;

	}


	/**
	 * 获取 Session 信息（用于调试）
	 */
	@GetMapping("/session/info")
	public Map<String, Object> getSessionInfo(HttpSession session) {
		Map<String, Object> result = new HashMap<>();

		result.put("sessionId", session.getId());
		result.put("creationTime", session.getCreationTime());
		result.put("lastAccessedTime", session.getLastAccessedTime());
		result.put("maxInactiveInterval", session.getMaxInactiveInterval());
		result.put("isNew", session.isNew());

		// 获取所有 Session 属性
		Map<String, Object> attributes = new HashMap<>();
		java.util.Enumeration<String> attributeNames = session.getAttributeNames();
		while (attributeNames.hasMoreElements()) {
			String name = attributeNames.nextElement();
			attributes.put(name, session.getAttribute(name));
		}
		result.put("attributes", attributes);

		return result;
	}


}