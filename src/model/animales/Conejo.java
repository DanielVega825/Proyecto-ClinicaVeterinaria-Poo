package model.animales;

import model.personas.Persona;

public class Conejo extends Animal {
    public Conejo(String name, byte age, Persona owner) {
        super(name, age, owner);
    }

    @Override
    public double costoConsulta() {
        return 35000.0;
    }
}
