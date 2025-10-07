package com.walmart.fixit.ChainResponsibilityDesignPattern;

public class InfoLevelLogProcessor extends LogProcessor{

	
	public InfoLevelLogProcessor(LogProcessor nextLoggerProcessor) {
		super(nextLoggerProcessor);
		// TODO Auto-generated constructor stub
	}
	
	public void log(int logLevel,String msg) {
		if(logLevel==INFO) {
			System.out.println("INFO: "+msg);
		}else {
			super.log(logLevel, msg);
		}
	}
	
}
