package com.example.demo;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
public class ShooterResource {
    @RequestMapping("/shooters")
    public List<Shooter> getShooters(){
        Shooter hawabaj=new Shooter();
        hawabaj.setAura(20);
        Shooter chipiyana=new Shooter();
        chipiyana.setAura(30);
        List<Shooter> list=new ArrayList<>();
        list.add(hawabaj);
        list.add(chipiyana);
        return list;
    }
}


//autowired
//id
//entity
//xml root element
//orm tool
//spring
