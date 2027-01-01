package org.example;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
//you can change the table name here 
@Entity
public class Shooter {
    Shooter(int aura,String name){
        this.aura=aura;
        this.name=name;
    }
    //important to add this one here
    public Shooter() {
    }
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
    @Id
    private Integer aura;

}
