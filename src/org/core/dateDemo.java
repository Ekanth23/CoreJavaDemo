package org.core;

import java.text.SimpleDateFormat;
import java.util.Date;

public class dateDemo {

    public static void main(String[] args)
    {
        Date d=new Date();
        SimpleDateFormat sd=new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
        SimpleDateFormat sdf=new SimpleDateFormat("MM/dd/yyyy");
//        System.out.println(d.toString());
        System.out.println(sdf.format(d));
        System.out.println(sd.format(d));
    }
}
