package org.core;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class CalendarDemo {
    public static void main(String[] args) {

        Calendar c=Calendar.getInstance();
        System.out.println(c.getTime());
        SimpleDateFormat sdf=new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
        System.out.println(sdf.format(c.getTime()));
        System.out.println(c.get(Calendar.DAY_OF_MONTH));
        System.out.println(c.get(Calendar.MINUTE));

    }
}
