package com.walmart.fixit.StrategyDesignPattern;

public class Vehicle {
	
	DriveStrategy obj;
	
	Vehicle(DriveStrategy obj){
		this.obj=obj;
	}
}
