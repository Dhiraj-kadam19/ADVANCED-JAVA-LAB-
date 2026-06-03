package com.demo.model;

public class MyUser {
private String usernamel;
private String password;
private String role;
public MyUser() {
	super();
}
public MyUser(String usernamel, String password, String role) {
	super();
	this.usernamel = usernamel;
	this.password = password;
	this.role = role;
}
public String getUsernamel() {
	return usernamel;
}
public void setUsernamel(String usernamel) {
	this.usernamel = usernamel;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public String getRole() {
	return role;
}
public void setRole(String role) {
	this.role = role;
}
@Override
public String toString() {
	return "MyUser [usernamel=" + usernamel + ", password=" + password + ", role=" + role + "]";
}


}
