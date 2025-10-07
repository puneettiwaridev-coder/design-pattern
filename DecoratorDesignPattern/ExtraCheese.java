package com.walmart.fixit.DecoratorDesignPattern;

public class ExtraCheese extends DecoratorTopplings{

	public ExtraCheese(BasePizza pizza) {
		super(pizza);
		// TODO Auto-generated constructor stub
	}

	@Override
	public int getCost() {
		// TODO Auto-generated method stub
		return pizza.getCost()+12;
	}
	
}
