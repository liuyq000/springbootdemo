package org.demo.model;

import java.io.Serializable;


public class SysUser implements Serializable {

	private Long userId;
	private String userNo;
	private String userName;
	private String userPassword;
	private String salt;
	private String loginName;
	private short isDel;

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}

	public String getUserNo() {
		return userNo;
	}

	public void setUserNo(String userNo) {
		this.userNo = userNo;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserPassword() {
		return userPassword;
	}

	public void setUserPassword(String userPassword) {
		this.userPassword = userPassword;
	}

	public String getSalt() {
		return salt;
	}

	public void setSalt(String salt) {
		this.salt = salt;
	}

	public String getLoginName() {
		return loginName;
	}

	public void setLoginName(String loginName) {
		this.loginName = loginName;
	}

	public short getIsDel() {
		return isDel;
	}

	public void setIsDel(short isDel) {
		this.isDel = isDel;
	}
}