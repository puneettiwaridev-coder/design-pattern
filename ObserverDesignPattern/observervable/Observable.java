package com.walmart.fixit.ObserverDesignPattern.observervable;

import com.walmart.fixit.ObserverDesignPattern.observer.Observer;

public interface Observable {
	void add(Observer obj);

	void remove(Observer obj);

	void setData(int newTemp);
	
	void notifyObservers();
	
	int getData();
}


//notify all users who pressed "notify when available/changed button" once stock comes back/stock changes  

