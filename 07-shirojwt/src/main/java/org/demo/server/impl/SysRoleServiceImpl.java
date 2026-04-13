package org.demo.server.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.demo.mapper.SysRoleMapper;
import org.demo.model.SysRole;
import org.demo.server.SysRoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SysRoleServiceImpl implements SysRoleService {

    @Autowired
    private SysRoleMapper sysRoleMapper;

    @Override
    public List<SysRole> getAll() {
        QueryWrapper<SysRole> wrapper = new QueryWrapper<>();
        return sysRoleMapper.selectList(wrapper);
    }


}
