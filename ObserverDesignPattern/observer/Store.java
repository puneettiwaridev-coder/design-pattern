package com.walmart.fixit.ObserverDesignPattern.observer;

import com.walmart.fixit.ObserverDesignPattern.observervable.WSObservableImpl;
import com.walmart.fixit.ObserverDesignPattern.observervable.Observable;

public class Store {

	public static void main(String[] args) {
			
		Observable obj=new WSObservableImpl();	
		
		Observer obj1=new MobileNotificationObserver("+919929924066", obj);
		//this observer will observe object 
		
		Observer obj2=new MobileNotificationObserver("+91941438744", obj);
		Observer obj3=new MobileNotificationObserver("+91942343234", obj);
		obj.add(obj1);
		obj.add(obj2);
		obj.add(obj3);
		
		obj.setData(23);
		
	}
}
