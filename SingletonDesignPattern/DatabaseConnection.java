package com.walmart.fixit.SingletonDesignPattern;

import lombok.Builder;

@Builder
public class DatabaseConnection {
	//no matter how many times it gets call its object should form only once 
	private static DatabaseConnection databaseConnection;
	
	private DatabaseConnection() {
		
	}
	
	public static DatabaseConnection getDatabaseConnection(){
		if(databaseConnection==null) {
			
			synchronized(DatabaseConnection.class) {
				if(databaseConnection==null) {
					databaseConnection=new DatabaseConnection();
				}
			}
		}
		return databaseConnection;
	}
	
}
