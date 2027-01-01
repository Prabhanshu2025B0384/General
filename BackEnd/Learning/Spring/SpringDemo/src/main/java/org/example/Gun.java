package org.example;

import java.util.*;

public class Gun  {
    private ramChuri churi;
    private int bullets;

    public Gun(int bullets) {
        this.bullets = bullets;
    }

    public Gun(){
        System.out.println("Bandook taandi hai bhaii");
    }
    public void shoot(){

        System.out.println("Humse bair lagake lale pad jaye jaan ka mahri gel mai do shooter rehte hai musalman ka  ");
    }
    public int getBullets(){
        return bullets;
    }


    public void setBullets(int bullets){
        this.bullets=bullets;
    }
}
