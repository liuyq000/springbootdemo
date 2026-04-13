package org.demo.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;
import org.demo.model.SysUserRole;

import java.util.List;

public interface SysUserRoleMapper extends BaseMapper<SysUserRole> {

    @Select("select rid from sys_user_role where uid = #{userId} ")
    List<String> getRolesByUserId(Long userId);


}