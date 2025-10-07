package com.walmart.fixit.DecoratorDesignPattern;

abstract class  DecoratorTopplings implements BasePizza{
	
	protected BasePizza pizza;
	
	public DecoratorTopplings(BasePizza pizza) {
		// TODO Auto-generated constructor stub
		this.pizza=pizza;
	}
	
	public abstract int getCost();
}
