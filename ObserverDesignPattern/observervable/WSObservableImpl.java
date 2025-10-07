package com.walmart.fixit.ObserverDesignPattern.observervable;

import java.util.ArrayList;
import java.util.List;

import com.walmart.fixit.ObserverDesignPattern.observer.Observer;

public class WSObservableImpl implements Observable{
	int currentTemp;
	
	List<Observer>displayObserver=new ArrayList<>();		

	@Override
	public void add(Observer obj) {
		// TODO Auto-generated method stub
		displayObserver.add(obj);
	}

	@Override
	public void remove(Observer obj) {
		// TODO Auto-generated method stub
		displayObserver.remove(obj);
	}

	@Override
	public void notifyObservers() {
		// TODO Auto-generated method stub
		for(Observer obj :displayObserver) {
			obj.update();
		}
	}

	@Override
	public void setData(int newTemp) {
		// TODO Auto-generated method stub
		currentTemp=newTemp;
		notifyObservers();
	}

	@Override
	public int getData() {
		// TODO Auto-generated method stub
		return currentTemp;
	}
}
