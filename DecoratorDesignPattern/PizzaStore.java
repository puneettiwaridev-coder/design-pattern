package com.walmart.fixit.DecoratorDesignPattern;

public class PizzaStore {
	
	public static void main(String [] args) {
		BasePizza pizza= new ExtraCheese( new Mushroom(new VegDelight()));
		System.out.println(pizza.getCost());

 
	}
	
	
}
