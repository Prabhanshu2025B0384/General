package org.example;

import java.util.ArrayList;
import java.util.List;

public class ShootersRepository {

    List<Shooters> l;

    public ShootersRepository() {
        l = new ArrayList<>();

        Shooters hawabaj = new Shooters();
        hawabaj.setAura(5);
        hawabaj.setName("Nikku Gujjar");

        Shooters chipiyana = new Shooters();
        chipiyana.setName("Piyush Tomar");
        chipiyana.setAura(50);

        l.add(hawabaj);
        l.add(chipiyana);
    }

    public List<Shooters> getShooters() {
        return l;
    }

    public void add(Shooters s) {
        l.add(s);
    }

    public Shooters getShooter(int aura) {
        for (Shooters s : l) {
            if (s.getAura() == aura) {
                return s;
            }
        }
        return null;
    }
}