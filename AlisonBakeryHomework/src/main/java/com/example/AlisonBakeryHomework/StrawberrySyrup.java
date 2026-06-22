package com.example.AlisonBakeryHomework;

import org.springframework.stereotype.Component;

@Component
public class StrawberrySyrup implements  Syrup{

    public String getSyrup(){
        return  "Strawberry Syrup";
    }
}
