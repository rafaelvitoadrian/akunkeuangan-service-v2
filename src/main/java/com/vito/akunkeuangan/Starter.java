package com.vito.akunkeuangan;

public class Starter {
    public static void main(String[] args) throws Exception {
        System.setProperty("processName", "AkunService");
        System.setProperty("instanceNumber", "0");
        AkunApplication.main(args);
    }
}

