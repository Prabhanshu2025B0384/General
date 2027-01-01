package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Shooter {
    public void setName(String name) {
        this.name = name;
    }

    public void setAura(Integer aura) {
        this.aura = aura;
    }

    public Integer getAura() {
        return aura;
    }

    public String getName() {
        return name;
    }

    private String name;
    private Integer aura;
    //Field Injection
    //@Autowired
    //private Gun gun;
    //Constructor Injection
    //public Shooter(Gun gun){
      //  this.gun=gun;
    //}
    @Autowired
    Projectile project;

    //Setter Injection
    //public void setGun(Gun gun){
    // this.gun=gun
    // }
    public void talk(){
        project.shoot();
        System.out.println("sup");
    }

}
