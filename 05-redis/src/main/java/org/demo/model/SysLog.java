package org.demo.model;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class SysLog implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private Long id;
    private Long userId;
    private String username;
    private String operation;
    private String method;
    private String params;
    private String url;
    private String ip;
    private Integer duration;
    private Integer status;
    private String errorMsg;
    private LocalDateTime createTime;
}