package org.demo.model;

import java.io.Serializable;


public class SysResources implements Serializable {

	private Long resId;
	private Long resParentId;
	private String resName;
	private short resType;
	private String resPath;
	private short resStatus;
	private short resIndex;
	private short isDel;

	public Long getResId() {
		return resId;
	}

	public void setResId(Long resId) {
		this.resId = resId;
	}

	public Long getResParentId() {
		return resParentId;
	}

	public void setResParentId(Long resParentId) {
		this.resParentId = resParentId;
	}

	public String getResName() {
		return resName;
	}

	public void setResName(String resName) {
		this.resName = resName;
	}

	public short getResType() {
		return resType;
	}

	public void setResType(short resType) {
		this.resType = resType;
	}

	public String getResPath() {
		return resPath;
	}

	public void setResPath(String resPath) {
		this.resPath = resPath;
	}

	public short getResStatus() {
		return resStatus;
	}

	public void setResStatus(short resStatus) {
		this.resStatus = resStatus;
	}

	public short getResIndex() {
		return resIndex;
	}

	public void setResIndex(short resIndex) {
		this.resIndex = resIndex;
	}

	public short getIsDel() {
		return isDel;
	}

	public void setIsDel(short isDel) {
		this.isDel = isDel;
	}

	@Override
	public String toString() {
		return "SysResources{" +
				"resId=" + resId +
				", resParentId=" + resParentId +
				", resName='" + resName + '\'' +
				", resType=" + resType +
				", resPath='" + resPath + '\'' +
				", resStatus=" + resStatus +
				", resIndex=" + resIndex +
				", isDel=" + isDel +
				'}';
	}
}