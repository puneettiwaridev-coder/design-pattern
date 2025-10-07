package com.walmart.fixit.ChainResponsibilityDesignPattern;

public class Main {

    public static void main(String args[]) {

        LogProcessor logObject = new InfoLevelLogProcessor(new DebugLevelLogProcessor(new ErrorLevelLogProcessor(null)));

        logObject.log(LogProcessor.ERROR, "exception happens");
        logObject.log(LogProcessor.DEBUG, "need to debug this ");
        logObject.log(LogProcessor.INFO, "just for info ");

    }

}
