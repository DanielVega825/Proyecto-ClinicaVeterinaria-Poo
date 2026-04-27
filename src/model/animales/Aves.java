package model.animales;

import model.personas.Persona;

public class Aves extends Animal{

    private double pesoGramos;

    public Aves(String name, byte age, Persona owner, double pesoGramos) {
        super(name, age, owner);
        this.pesoGramos = pesoGramos;
    }

    public double getPesoGramos() {
        return pesoGramos;
    }



    @Override
    public double costoConsulta() {
        return 28000 + 500 * getPesoGramos();
    }


}
