package com.example.AlisonBakeryHomework;


import org.springframework.stereotype.Component;

@Component
public class ChocolateFrosting implements Frosting{

    public String getFrostingType(){
        return "Chocolate Frosting";
    }
}
