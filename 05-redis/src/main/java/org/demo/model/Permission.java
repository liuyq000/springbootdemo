package org.demo.model;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class Permission implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private Long id;
    private String permissionCode;
    private String permissionName;
    private Long parentId;
    private Integer type;
    private String url;
    private String method;
    private Integer sort;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}