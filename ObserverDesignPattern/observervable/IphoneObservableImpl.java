package com.walmart.fixit.ObserverDesignPattern.observervable;

import java.util.List;

import com.walmart.fixit.ObserverDesignPattern.observer.Observer;

public class IphoneObservableImpl implements Observable{

	List<Observer>observers;
	Integer quantity;
	
	@Override
	public void add(Observer obj) {
		observers.add(obj);
	}

	@Override
	public void remove(Observer obj) {
		observers.remove(obj);
	}

	@Override
	public void setData(int newTemp) {
		quantity=newTemp;
		notify();
	}

	@Override
	public void notifyObservers() {
		for(int i=0;i<observers.size();i++) {
			observers.get(i).update();
		}
	}

	@Override
	public int getData() {
		
		return 0;
	}

}
