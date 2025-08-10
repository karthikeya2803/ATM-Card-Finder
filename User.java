package com.facebook;

public class User {
    private String atm;
    private String phnumber;
    private String name;
	public String getAtm() {
		return atm;
	}
	public void setAtm(String atm) {
		this.atm = atm;
	}
	public String getPhnumber() {
		return phnumber;
	}
	public void setPhnumber(String phnumber) {
		this.phnumber = phnumber;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public User(String atm, String phnumber, String name) {
		super();
		this.atm = atm;
		this.phnumber = phnumber;
		this.name = name;
	}
	public User() {
		super();
	}
	@Override
	public String toString() {
		return "User [atm=" + atm + ", phnumber=" + phnumber + ", name=" + name + "]";
	}
	    
    
}
