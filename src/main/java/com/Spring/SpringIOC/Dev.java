package com.Spring.SpringIOC;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;


@Component
public class Dev {

    @Autowired
    @Qualifier("laptop")
    private Computer com;

    public void build() {
        com.compile();
        System.out.println("Building application...");
    }
}


