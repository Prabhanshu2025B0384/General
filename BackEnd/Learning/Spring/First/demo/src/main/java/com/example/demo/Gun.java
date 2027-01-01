package com.example.demo;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
//@Qualifier
public class Gun implements Projectile {
    public void shoot(){
        System.out.println("Shhoter musalman ka ");
    }
}
