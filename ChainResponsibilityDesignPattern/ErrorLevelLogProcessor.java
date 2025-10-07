package com.walmart.fixit.ChainResponsibilityDesignPattern;

public class ErrorLevelLogProcessor extends LogProcessor{
	public ErrorLevelLogProcessor(LogProcessor nextLoggerProcessor) {
		super(nextLoggerProcessor);
		// TODO Auto-generated constructor stub
	}
	
	public void log(int logLevel,String msg) {
		if(logLevel==ERROR) {
			System.out.println("ERROR: "+msg);
		}else {
			super.log(logLevel, msg);
		}
	}
}
