package com.training.singleton;

public class Report {
    private static Report report=null;

    private Report() {
    }
    public static Report getInstance() {
        if(report==null){
            report=new Report();
        }
        return report;
    }
}
