package org.demo.controller;

import org.demo.model.SysRole;
import org.demo.server.SysRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 跟踪此service 最后的mapper为  在resource文件下的mapper包下的*.xml文件
 * 该包在启动类由@MapperScan("org.demo.mapper") 写入
 */
@RestController
public class SysRoleController {

	@Autowired
	private SysRoleService roleService;

	@RequestMapping("/getSysRoles")
	public List<SysRole> getRoles() {
		return roleService.getAll();
	}

    
}