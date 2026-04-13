package org.demo.controller;

import org.demo.model.SysUser;
import org.demo.server.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 跟踪此service 最后的mapper为 extends BaseMapper<SysUser>
 *     这是 mybatis-plus提供的增强
 */
@RestController
public class SysUserController {

	@Autowired
	private SysUserService sysUserService;

	@RequestMapping("/getSysUsers")
	public List<SysUser> getUsers() {
		return sysUserService.getAll();
	}

    
}