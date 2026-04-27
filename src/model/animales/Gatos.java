package model.animales;

import model.interfaces.IAsegurable;
import model.personas.Persona;

import java.util.ArrayList;
import java.util.List;

public class Gatos extends Animal implements IVacunable, IAsegurable {

    private List<String> vacunas;
    private boolean esEsterilizado;

    public Gatos(String name, byte age, Persona owner, boolean esterilizado) {
        super(name, age, owner);
        this.esEsterilizado = esterilizado;
        this.vacunas = new ArrayList<>();
    }

    public List<String> getVacunas() {
        return vacunas;
    }

    @Override
    public double costoConsulta() {

        return 38000;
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
        if  (esEsterilizado) {
            return 120000;
        }  else {
            return 200000;
        }

    }

    @Override
    public String obtenerNumeroPoliza() {

        return "POL-CAT-" + getName();
    }
}
