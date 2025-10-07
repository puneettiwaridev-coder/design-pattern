package com.walmart.fixit.ChainResponsibilityDesignPattern;

public class DebugLevelLogProcessor extends LogProcessor{
	public DebugLevelLogProcessor(LogProcessor nextLoggerProcessor) {
		super(nextLoggerProcessor);
		// TODO Auto-generated constructor stub
	}
	
	public void log(int logLevel,String msg) {
		if(logLevel==DEBUG) {
			System.out.println("DEBUG: "+msg);
		}else {
			super.log(logLevel, msg);
		}
	}
}
