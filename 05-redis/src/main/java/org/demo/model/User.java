package org.demo.model;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private Long id;
    private String username;
    private String password;
    private String nickname;
    private int age;
    private String salt;
    private String email;
    private String phone;
    private String avatar;
    private String role;
    private String permissions;
    private Integer status;
    private LocalDateTime lastLoginTime;
    private String lastLoginIp;
    private Integer loginCount;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private Integer deleted;
}