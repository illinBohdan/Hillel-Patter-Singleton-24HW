package org.exampl.app;

public class PrintLog {

    public void printLog(String className){
        System.out.println(Logger.log() + className + " -> " +  Logger.getInstance());
    }
}
