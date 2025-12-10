package com.wipro.prs.util;

public class PatientNotFoundException extends Exception{

    public PatientNotFoundException(){
        super("PatientNotFoundException Occured");
    }

    public PatientNotFoundException(String msg)
    {
        super(msg);
    }
}
