package model.animales;

import model.interfaces.IAsegurable;
import model.personas.Persona;

import java.util.ArrayList;
import java.util.List;

public class Perros extends Animal implements IVacunable, IAsegurable {

    private String raza;
    private List<String> vacunas;

    public Perros(String name, byte age, Persona owner, String raza) {
        super(name, age, owner);
        this.raza = raza;
        this.vacunas = new ArrayList<>();
    }

    public List<String> getVacunas() {
        return vacunas;
    }

    @Override
    public double costoConsulta() {

        return 45000 + (getAge() * 3000);
    }

    //Interfaz IVacunable
    @Override
    public void registrarVacuna(String nombre) {
        vacunas.add(nombre);
    }

    @Override
    public int getVacunaAplicadas() {
        return vacunas.size();
    }

    //Interfaz IAsegurable
    @Override
    public double calcularPrimaSeguro() {
        return 80000 * getAge();
    }

    @Override
    public String obtenerNumeroPoliza() {
        return "POL-DOG-" + getName();
    }
}
