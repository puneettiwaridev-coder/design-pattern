package com.walmart.fixit.ChainResponsibilityDesignPattern;

public class LogProcessor {
	LogProcessor nextLoggerProcessor;
	
	public static int INFO=1;
	public static int DEBUG=2;
	public static int ERROR=3;
	
	public LogProcessor(LogProcessor logProcessor) {
		// TODO Auto-generated constructor stub
		this.nextLoggerProcessor=logProcessor;
	}
	
	public void log(int logLevel,String message) {
		if(nextLoggerProcessor!=null) {
			nextLoggerProcessor.log(logLevel,message);
		}
	}
}
