package com.walmart.fixit.ObserverDesignPattern.observer;

import com.walmart.fixit.ObserverDesignPattern.observervable.Observable;

public class MobileNotificationObserver implements Observer{

	Observable objObservable;
	String mobileNumber;
	
	public MobileNotificationObserver(String mobileNumber,Observable objObservable) {
		// TODO Auto-generated constructor stub
		this.objObservable=objObservable;
		this.mobileNumber=mobileNumber;
	}
	
	@Override
	public void update() {
		// TODO Auto-generated method stub
		sendMessageOnMobile(mobileNumber,"Temp changed sent successfully");
	}
	private void sendMessageOnMobile(String mobileNumber,String msg) {
		System.out.println(mobileNumber+ "=>"+msg+"New Temp="+objObservable.getData());
	}
}
