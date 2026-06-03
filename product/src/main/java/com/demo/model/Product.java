package com.demo.model;

import java.time.LocalDate;

public class Product {
private int pid;
private String pname;
private int qty;
private double  price;
private LocalDate mfgdate;
public Product() {
	super();
}
public Product(int pid2, String pname2, int qty2, double price2, LocalDate ldt) {
	// TODO Auto-generated constructor stub
}
public int getPid() {
	return pid;
}
public void setPid(int pid) {
	this.pid = pid;
}
public String getPname() {
	return pname;
}
public void setPname(String pname) {
	this.pname = pname;
}
public int getQty() {
	return qty;
}
public void setQty(int qty) {
	this.qty = qty;
}
public double getPrice() {
	return price;
}
public void setPrice(double price) {
	this.price = price;
}
public LocalDate getMfgdate() {
	return mfgdate;
}
public void setMfgdate(LocalDate mfgdate) {
	this.mfgdate = mfgdate;
}
@Override
public String toString() {
	return "Product [pid=" + pid + ", pname=" + pname + ", qty=" + qty + ", price=" + price + ", mfgdate=" + mfgdate
			+ "]";
}

}
