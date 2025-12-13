package org.exampl.app;

import org.exampl.app.first.First;
import org.exampl.app.second.Second;

public class Main {
    public static void main(String[] args) {

        new PrintLog().printLog(Main.class.getSimpleName());
        new First();
        new Second();


    }
}
