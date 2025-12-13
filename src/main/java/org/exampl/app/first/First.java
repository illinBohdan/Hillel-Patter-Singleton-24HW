package org.exampl.app.first;

import org.exampl.app.PrintLog;

import static org.exampl.app.Logger.log;

public class First {

    public First(){
        new PrintLog().printLog(this.getClass().getSimpleName());
    }
}
