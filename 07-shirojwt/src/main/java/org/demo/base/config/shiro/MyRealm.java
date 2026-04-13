//package org.demo.base.config.shiro;
//
//import org.apache.shiro.authc.*;
//import org.apache.shiro.authz.AuthorizationInfo;
//import org.apache.shiro.authz.SimpleAuthorizationInfo;
//import org.apache.shiro.realm.AuthorizingRealm;
//import org.apache.shiro.subject.PrincipalCollection;
//import org.apache.shiro.util.ByteSource;
//import org.demo.mapper.SysRoleResMapper;
//import org.demo.mapper.SysUserRoleMapper;
//import org.demo.model.SysUser;
//import org.demo.server.SysUserService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Component;
//
//import java.util.List;
//
////@Component
//public class MyRealm extends AuthorizingRealm {
//
//    @Autowired
//    private SysUserService sysUserService;
//
//    @Autowired
//    private SysUserRoleMapper sysUserRoleMapper;
//
//    @Autowired
//    private SysRoleResMapper sysRoleResMapper;
//
//    /**
//     * 只有当需要检测用户权限的时候才会调用此方法，例如checkRole,checkPermission之类的
//     */
//    @Override
//    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principals) {
//        System.out.println("权限配置-->MyShiroRealm.doGetAuthorizationInfo()");
//        SimpleAuthorizationInfo authorizationInfo = new SimpleAuthorizationInfo();
//        SysUser userInfo = (SysUser) principals.getPrimaryPrincipal();
//        //根据用户信息得到 角色信息和权限信息
//        List<String> roleids = sysUserRoleMapper.getRolesByUserId(userInfo.getUserId());
//        authorizationInfo.addRoles(roleids);
//        List<String> resIds = sysRoleResMapper.getResByRIds(roleids);
//        authorizationInfo.addStringPermissions(resIds);
//
//        return authorizationInfo;
//    }
//
//    /**
//     * 默认使用此方法进行用户名正确与否验证，错误抛出异常即可。
//     */
//    @Override
//    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken auth) throws AuthenticationException {
//        String username = auth.getPrincipal().toString();
//        SysUser sysUser = sysUserService.getUserByName(username);
//        if (sysUser == null) throw new UnknownAccountException("用户不存在");
//
//        /**
//         * 看这个类的构造参数
//         */
//        AuthenticationInfo authenticationInfo = new SimpleAuthenticationInfo(sysUser
//                , sysUser.getUserPassword(), ByteSource.Util.bytes(sysUser.getSalt())
//                , getName());
//
//        return authenticationInfo;
//    }
//}
