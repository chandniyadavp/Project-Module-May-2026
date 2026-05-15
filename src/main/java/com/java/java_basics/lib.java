package com.java.java_basics;

import java.time.LocalDateTime;

public interface lib {

     static String getGreeting()
    {

int hour = LocalDateTime.now().getHour();


        if(hour<12)
{
            return "good morning";
    }

    else if(hour<18)
    {
        return "good afternoon";
    }

    else
    {
        return "good evening";
    }
    
    
}
}
