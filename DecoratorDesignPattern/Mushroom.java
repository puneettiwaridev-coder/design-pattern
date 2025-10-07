package com.walmart.fixit.DecoratorDesignPattern;

public class Mushroom extends DecoratorTopplings{

	public Mushroom(BasePizza pizza) {
		super(pizza);
		// TODO Auto-generated constructor stub
	}

	@Override
	public int getCost() {
		// TODO Auto-generated method stub
		return pizza.getCost()+23;
	}

}
