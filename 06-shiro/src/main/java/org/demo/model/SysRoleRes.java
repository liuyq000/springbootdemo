package org.demo.model;

import java.io.Serializable;


public class SysRoleRes implements Serializable {

	private Long id;
	private int resid;
	private int rid;
	private short isDel;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public int getResid() {
		return resid;
	}

	public void setResid(int resid) {
		this.resid = resid;
	}

	public int getRid() {
		return rid;
	}

	public void setRid(int rid) {
		this.rid = rid;
	}

	public short getIsDel() {
		return isDel;
	}

	public void setIsDel(short isDel) {
		this.isDel = isDel;
	}

	@Override
	public String toString() {
		return "SysRoleRes{" +
				"id=" + id +
				", resid=" + resid +
				", rid=" + rid +
				", isDel=" + isDel +
				'}';
	}
}