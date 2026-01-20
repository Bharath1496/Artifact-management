package com.dyashin.studentfactory.util;

import java.util.Scanner;

public class ScannerFactory {
    private static final Scanner scanner =new Scanner(System.in);

    private ScannerFactory() {

    }
    public static String getString() {
        return scanner.nextLine();
    }
    public static int getInteger(){
        return scanner.nextInt();
    }
}
