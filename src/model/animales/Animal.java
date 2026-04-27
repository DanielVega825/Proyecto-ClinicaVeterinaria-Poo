package model.animales;

import model.personas.Persona;

public abstract class Animal {
    private String name;
    private byte age;
    private Persona owner;


    public Animal(String name, byte age, Persona owner) {

        this.name = name;
        this.age = age;
        this.owner = owner;
    }

    //Getters


    public String getName() {
        return name;
    }

    public byte getAge() {
        return age;
    }

    public Persona getOwner() {
        return owner;
    }

    //Setter


    public void setName(String name) {
        this.name = name;
    }

    public String imprimirFicha() {
        StringBuilder sb = new StringBuilder();
        sb.append(getName())
                .append(" tiene ")
                .append(getAge())
                .append(" años y el propientario es: ")
                .append(getOwner().getNombre());
        return sb.toString();
    }

    // Metodos abstractos
    public abstract double costoConsulta();
}
