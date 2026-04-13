package org.demo.server;

import org.demo.model.SysUser;

import java.util.List;

public interface SysUserService {

    List<SysUser> getAll();

    SysUser getUserByName(String userName);
}
