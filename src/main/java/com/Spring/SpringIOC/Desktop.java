package com.Spring.SpringIOC;

import org.springframework.boot.context.properties.bind.Name;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component
public class Desktop implements Computer{

    public void compile(){
        System.out.println("Compiling in Desktop");
    }
}
