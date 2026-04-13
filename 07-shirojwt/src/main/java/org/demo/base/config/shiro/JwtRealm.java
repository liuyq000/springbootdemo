package org.demo.base.config.shiro;

import io.jsonwebtoken.Claims;
import org.apache.shiro.authc.*;
import org.apache.shiro.authz.AuthorizationInfo;
import org.apache.shiro.authz.SimpleAuthorizationInfo;
import org.apache.shiro.realm.AuthorizingRealm;
import org.apache.shiro.subject.PrincipalCollection;
import org.demo.base.config.jwt.JwtToken;
import org.demo.base.config.jwt.JwtUtil;
import org.demo.mapper.SysRoleResMapper;
import org.demo.mapper.SysUserRoleMapper;
import org.demo.server.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;

@Component
public class JwtRealm extends AuthorizingRealm {

    @Resource
    private JwtUtil jwtUtil;

    @Resource
    private RedisTemplate<String, Object> redisTemplate;

    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private SysUserRoleMapper sysUserRoleMapper;

    @Autowired
    private SysRoleResMapper sysRoleResMapper;

    // 声明只处理JwtToken
    @Override
    public boolean supports(AuthenticationToken token) {
        return token instanceof JwtToken;
    }

    // 🔐 认证：验证JWT有效性
    @Override
    protected AuthenticationInfo doGetAuthenticationInfo(AuthenticationToken authToken) throws AuthenticationException {
        String token = (String) authToken.getCredentials();
        Claims claims = jwtUtil.parseToken(token);
        // 检查黑名单（强制下线）
        String jti = claims.getId();
        if (Boolean.TRUE.equals(redisTemplate.hasKey("jwt:blacklist:" + jti))) {
            throw new DisabledAccountException("Token已被注销");
        }

        // 验证用户状态（可选：查询数据库确认用户未被禁用）
        // String userId = claims.getSubject();
        // if (!userService.isActive(userId)) throw new DisabledAccountException("账号已被禁用");


        return new SimpleAuthenticationInfo(claims, token, getName());
    }

    // 🔒 授权：从Token中获取权限（减少DB查询）
    @Override
    protected AuthorizationInfo doGetAuthorizationInfo(PrincipalCollection principals) {
//        UserPrincipal  userPrincipal = (UserPrincipal)principals.getPrimaryPrincipal();
        Claims  claims = (Claims)principals.getPrimaryPrincipal();
        // 从Token中提取权限（在JwtFilter中已放入Subject的sessionAttributes）
        // 注意：由于禁用了Session，我们通过ThreadLocal或请求属性传递权限
        // 这里简化处理：实际项目中建议在JwtFilter解析Token后将权限存入请求属性

//        String  permsSetString = ( String )redisTemplate.opsForValue().get(RedisPrefix.SHIROPERFIX +openid);


        long userId = Long.parseLong(claims.getSubject());
        //根据用户信息得到 角色信息和权限信息
        List<String> roleids = sysUserRoleMapper.getRolesByUserId(userId);
        List<String> resIds = sysRoleResMapper.getResByRIds(roleids);

        SimpleAuthorizationInfo info = new SimpleAuthorizationInfo();
        info.addRoles(roleids);
        info.addStringPermissions(resIds);
        // 方案：从当前Subject的sessionAttributes获取（需在JwtFilter中设置）
        // 由于禁用Session，我们使用请求属性传递（见JwtFilter）
        // 此处仅为示例，实际授权逻辑建议在业务层处理或使用方案B

        // ⚠️ 方案B（推荐）：每次查询数据库（适合权限频繁变动场景）
        // List<String> perms = permissionService.getUserPermissions(userId);
        // info.setStringPermissions(perms);

        return info;
    }
}