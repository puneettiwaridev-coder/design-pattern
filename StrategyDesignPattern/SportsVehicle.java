package com.walmart.fixit.StrategyDesignPattern;

public class SportsVehicle extends Vehicle{

	SportsVehicle(DriveStrategy obj) {
		super(new SpecialDriveStrategy());
		// TODO Auto-generated constructor stub
	}
	
	

}
