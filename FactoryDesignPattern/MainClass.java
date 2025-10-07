package com.walmart.fixit.FactoryDesignPattern;

public class MainClass {
	
	public static void main(String[]args) {
		ShapeFactory sFactory=new ShapeFactory();
	Shape objShape=	sFactory.getShape("RECTANGLE".toLowerCase());
		objShape.draw();
	}

}
