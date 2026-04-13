package org.demo.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.demo.entity.SysUser;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author YourName
 * @since 2026-03-29
 */
public interface SysUserService extends IService<SysUser> {

    SysUser getUserByName(String userName);

}
