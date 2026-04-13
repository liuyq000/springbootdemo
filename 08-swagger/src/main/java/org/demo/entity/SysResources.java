package org.demo.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 
 * </p>
 *
 * @author YourName
 * @since 2026-03-29
 */
@TableName("sys_resources")
public class SysResources implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "res_id", type = IdType.AUTO)
    private Integer resId;

    @TableField("res_parent_id")
    private Integer resParentId;

    /**
     * 资源名称
     */
    @TableField("res_name")
    private String resName;

    /**
     * 资源类型
     */
    @TableField("res_type")
    private Integer resType;

    /**
     * 资源路径	资源路径
     */
    @TableField("res_path")
    private String resPath;

    /**
     * 资源状态
     */
    @TableField("res_status")
    private Integer resStatus;

    /**
     * 资源序列
     */
    @TableField("res_index")
    private Integer resIndex;

    @TableField("is_del")
    @TableLogic
    private Integer isDel;

    @TableField("version")
    private Integer version;

    @TableField("create_no")
    private String createNo;

    @TableField("create_name")
    private String createName;

    @TableField("create_time")
    private LocalDateTime createTime;

    @TableField("update_no")
    private String updateNo;

    @TableField("update_name")
    private String updateName;

    @TableField("update_time")
    private LocalDateTime updateTime;

    public Integer getResId() {
        return resId;
    }

    public void setResId(Integer resId) {
        this.resId = resId;
    }
    public Integer getResParentId() {
        return resParentId;
    }

    public void setResParentId(Integer resParentId) {
        this.resParentId = resParentId;
    }
    public String getResName() {
        return resName;
    }

    public void setResName(String resName) {
        this.resName = resName;
    }
    public Integer getResType() {
        return resType;
    }

    public void setResType(Integer resType) {
        this.resType = resType;
    }
    public String getResPath() {
        return resPath;
    }

    public void setResPath(String resPath) {
        this.resPath = resPath;
    }
    public Integer getResStatus() {
        return resStatus;
    }

    public void setResStatus(Integer resStatus) {
        this.resStatus = resStatus;
    }
    public Integer getResIndex() {
        return resIndex;
    }

    public void setResIndex(Integer resIndex) {
        this.resIndex = resIndex;
    }
    public Integer getIsDel() {
        return isDel;
    }

    public void setIsDel(Integer isDel) {
        this.isDel = isDel;
    }
    public Integer getVersion() {
        return version;
    }

    public void setVersion(Integer version) {
        this.version = version;
    }
    public String getCreateNo() {
        return createNo;
    }

    public void setCreateNo(String createNo) {
        this.createNo = createNo;
    }
    public String getCreateName() {
        return createName;
    }

    public void setCreateName(String createName) {
        this.createName = createName;
    }
    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }
    public String getUpdateNo() {
        return updateNo;
    }

    public void setUpdateNo(String updateNo) {
        this.updateNo = updateNo;
    }
    public String getUpdateName() {
        return updateName;
    }

    public void setUpdateName(String updateName) {
        this.updateName = updateName;
    }
    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }

    @Override
    public String toString() {
        return "SysResources{" +
            "resId=" + resId +
            ", resParentId=" + resParentId +
            ", resName=" + resName +
            ", resType=" + resType +
            ", resPath=" + resPath +
            ", resStatus=" + resStatus +
            ", resIndex=" + resIndex +
            ", isDel=" + isDel +
            ", version=" + version +
            ", createNo=" + createNo +
            ", createName=" + createName +
            ", createTime=" + createTime +
            ", updateNo=" + updateNo +
            ", updateName=" + updateName +
            ", updateTime=" + updateTime +
        "}";
    }
}
