package com.academy.application.entity;

import jakarta.persistence.*;

@Entity
public class Admin {
	@Id
	private int adminId;
	
	@Column(unique=true)
	private String userName;
	private String password;
	
	@Column(unique=true)
	private String email;
	private String contactNo;
	public Admin() {
	}
	public Admin(String userName, String password, String email, String contactNo) {
		super();
		this.userName = userName;
		this.password = password;
		this.email = email;
		this.contactNo = contactNo;
	}
	
	
	
	public int getAdminId() {
		return adminId;
	}
	public void setAdminId(int adminId) {
		this.adminId = adminId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getContactNo() {
		return contactNo;
	}
	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}	
}
