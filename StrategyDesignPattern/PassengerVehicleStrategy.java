package com.walmart.fixit.StrategyDesignPattern;

public class PassengerVehicleStrategy extends Vehicle{

	PassengerVehicleStrategy(DriveStrategy obj) {
		super(new NormalDriveStrategy());
		// TODO Auto-generated constructor stub
	}

}
