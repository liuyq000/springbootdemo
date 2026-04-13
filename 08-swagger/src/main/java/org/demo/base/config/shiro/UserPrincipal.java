package org.demo.base.config.shiro;

import java.io.Serializable;
import java.util.List;

public class UserPrincipal implements Serializable {
    private Long userId;
    private List<String> roles;
    private List<String> permissions;


    public UserPrincipal(Long userId, List<String> roles, List<String> permissions) {
        this.userId = userId;
        this.roles = roles;
        this.permissions = permissions;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public List<String> getPermissions() {
        return permissions;
    }

    public void setPermissions(List<String> permissions) {
        this.permissions = permissions;
    }

    public List<String> getRoles() {
        return roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }
}