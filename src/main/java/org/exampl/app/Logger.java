package org.exampl.app;

public class Logger {
    private static Logger logger;

    private Logger() {
    }

    public static Logger getInstance() {

        if(logger == null){
            logger = new Logger();
        }
        return logger;
    }

    public static String log(){
        return "Printed object of Logger from ";
    }
}
