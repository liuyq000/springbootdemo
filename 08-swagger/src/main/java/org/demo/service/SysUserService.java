package org.demo.service;

import org.demo.entity.SysUser;
import com.baomidou.mybatisplus.extension.service.IService;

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
