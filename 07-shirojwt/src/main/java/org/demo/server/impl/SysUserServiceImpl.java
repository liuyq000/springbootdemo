package org.demo.server.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.demo.mapper.SysUserMapper;
import org.demo.model.SysUser;
import org.demo.server.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SysUserServiceImpl implements SysUserService {

    @Autowired
    private SysUserMapper sysUserMapper;

    @Override
    public List<SysUser> getAll() {
        QueryWrapper<SysUser> wrapper = new QueryWrapper<>();
        return sysUserMapper.selectList(wrapper);
    }

    @Override
    public SysUser getUserByName(String userName) {
        QueryWrapper<SysUser> wrapper = new QueryWrapper<>();
        wrapper.eq("user_name", userName);
        SysUser sysUser = sysUserMapper.selectOne(wrapper);
        return sysUser;
    }


}
