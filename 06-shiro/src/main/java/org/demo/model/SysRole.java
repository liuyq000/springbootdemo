package org.demo.model;

import java.io.Serializable;


public class SysRole implements Serializable {

	private Long roleId;
	private String roleName;
	private String roleCode;
	private String roleType;
	private short isDel;


	public Long getRoleId() {
		return roleId;
	}

	public void setRoleId(Long roleId) {
		this.roleId = roleId;
	}


	public short getIsDel() {
		return isDel;
	}

	public void setIsDel(short isDel) {
		this.isDel = isDel;
	}

	public String getRoleName() {
		return roleName;
	}

	public void setRoleName(String roleName) {
		this.roleName = roleName;
	}

	public String getRoleCode() {
		return roleCode;
	}

	public void setRoleCode(String roleCode) {
		this.roleCode = roleCode;
	}

	public String getRoleType() {
		return roleType;
	}

	public void setRoleType(String roleType) {
		this.roleType = roleType;
	}


	@Override
	public String toString() {
		return "SysRole{" +
				"roleId=" + roleId +
				", roleName='" + roleName + '\'' +
				", roleType='" + roleType + '\'' +
				", isDel='" + isDel + '\'' +
				'}';
	}
}