package com.walmart.fixit.ObserverDesignPattern.observer;

import com.walmart.fixit.ObserverDesignPattern.observervable.Observable;

public class EmailNotificationObserver implements Observer{

	Observable objObservable;
	String emailId;
	
	public EmailNotificationObserver(String emailId,Observable objObservable) {
		// TODO Auto-generated constructor stub
		this.objObservable=objObservable;
		this.emailId=emailId;
		
	}
	
	@Override
	public void update() {
		// TODO Auto-generated method stub
		
	}

}
