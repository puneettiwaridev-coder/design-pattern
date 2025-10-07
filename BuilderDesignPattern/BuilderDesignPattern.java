package com.walmart.fixit.BuilderDesignPattern;

class UserBuilder{
	String userName;
	String userId;
	String emailId;
	
	public UserBuilder setUserId(String userId) {
		this.userId = userId;
		return this;
	}
	
	public UserBuilder setUserName(String userName) {
		this.userName = userName;
		return this;
	}

	public UserBuilder setEmailId(String emailId) {
		this.emailId = emailId;
		return this;
	}
	
	public BuilderDesignPattern build() {
		return new BuilderDesignPattern(this);
	}
	
	public static UserBuilder builder() {
		return new UserBuilder();
	}
	
}
public class BuilderDesignPattern {
	String userName;
	String userId;
	String emailId;
	
	BuilderDesignPattern(UserBuilder user){
		this.userName=user.userName;
		this.userId=user.userId;
		this.emailId=user.emailId;
	}

	public String getUserName() {
		return userName;
	}
	
	public String getEmailId() {
		return emailId;
	}

	public String getUserId() {
		return userId;
	}
	
	public static void main(String [] args) {
		BuilderDesignPattern user=UserBuilder.builder().setEmailId("erwerw").setUserName("p0t02g2").build();
	}
	
}
