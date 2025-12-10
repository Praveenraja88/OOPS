package com.wipro.prs.util;

public class VisitNotFoundException extends Exception{

    public  VisitNotFoundException(){
        super("VisitNotFoundException Occured");
    }

    public  VisitNotFoundException(String msg)
    {
        super(msg);
    }
}
