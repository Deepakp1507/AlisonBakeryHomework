package com.example.AlisonBakeryHomework;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class ChocolateSyrup implements  Syrup{

    public String getSyrup(){
        return  "Chocolate Syrup";
    }
}
