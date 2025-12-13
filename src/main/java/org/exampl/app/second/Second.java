package org.exampl.app.second;

import org.exampl.app.PrintLog;

public class Second {

       public Second() {
           new PrintLog().printLog(this.getClass().getSimpleName());
       }
}
