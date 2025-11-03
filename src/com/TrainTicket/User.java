package com.TrainTicket;

public class User {
	private static int idCounter=1;
	private final int id;
	private String name;
	private String password;
	 private String mobileNumber;
	 private String email;
	 
	 
	 public User( String name, String password, String mobileNumber, String email) {
		super();
		this.id= idCounter++;
		this.name = name;
		this.password = password;
		this.mobileNumber = mobileNumber;
		this.email = email;
	 }


	 public String getName() {
		 return name;
	 }


	 public void setName(String name) {
		 this.name = name;
	 }


	 public String getPassword() {
		 return password;
	 }


	 public void setPassword(String password) {
		 this.password = password;
	 }


	 public String getMobileNumber() {
		 return mobileNumber;
	 }


	 public void setMobileNumber(String mobileNumber) {
		 this.mobileNumber = mobileNumber;
	 }


	 public String getEmail() {
		 return email;
	 }


	 public void setEmail(String email) {
		 this.email = email;
	 }


	 public int getId() {
		 return id;
	 }


	 @Override
	 public String toString() {
		return "User [id=" + id + ", name=" + name + ", password=" + password + ", mobileNumber=" + mobileNumber
				+ ", email=" + email + "]";
	 }
	 
	 
	
	
	
	
	
	

}
