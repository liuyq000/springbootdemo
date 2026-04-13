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
import org.demo.entity.*;
import org.demo.mapper.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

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
    @GetMapping("/getUsers")
	public List<SysUser> getUsers() {
		QueryWrapper<SysUser> wrapper = new QueryWrapper<>();
		return sysUserMapper.selectList(wrapper);
	}

	@RequiresPermissions("/getRoles")
	@GetMapping("/getRoles")
	public List<SysRole> getRoles() {
		QueryWrapper<SysRole> wrapper = new QueryWrapper<>();
		return sysRoleMapper.selectList(wrapper);
	}


	@GetMapping("/getRes")
	public List<SysResources> getRes() {
		QueryWrapper<SysResources> wrapper = new QueryWrapper<>();
		return sysResourcesMapper.selectList(wrapper);
	}

	@GetMapping("/getUseRoles")
	public List<SysUserRole> getuseroles() {
		QueryWrapper<SysUserRole> wrapper = new QueryWrapper<>();
		return sysUserRoleMapper.selectList(wrapper);
	}

	@GetMapping("/getRoleRes")
	public List<SysRoleRes> getRoleRes() {
		QueryWrapper<SysRoleRes> wrapper = new QueryWrapper<>();
		return sysRoleResMapper.selectList(wrapper);
	}

	@GetMapping("/test-auth")
	public ResString testAuth() {
		Subject subject = SecurityUtils.getSubject();
		return new ResString("Authenticated: " + subject.isAuthenticated() +
				", Roles: " + ((SysUser) subject.getPrincipal()).getLoginName() +
				", Permissions: " + ((SysUser) subject.getPrincipal()).getUserName());
	}

	@GetMapping("/test-login")
	public String testLogin() {
		try {
			UsernamePasswordToken token = new UsernamePasswordToken("test", "test");
			SecurityUtils.getSubject().login(token);
			return "Login success!";
		} catch (AuthenticationException e) {
			return "Login failed: " + e.getMessage();
		}
	}

	@GetMapping("/terror")
	public String terror() {
		throw new BaseCoreException(BaseErrorCode.ERROR_CODE_AL_0000,"资源","2");
	}


	@GetMapping("/test")
	public ResString test() {

//		return new ResString("123");
		return null;

	}


}