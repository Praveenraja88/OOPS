package com.wipro.prs.util;

public class InvalidMedicalRecordException extends Exception{

    public InvalidMedicalRecordException(){
        super("InvalidMedicalRecordException Occured");
    }

    public InvalidMedicalRecordException(String msg)
    {
        super(msg);
    }
}
