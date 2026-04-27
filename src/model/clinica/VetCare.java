package model.clinica;

import model.interfaces.IAsegurable;

public class VetCare implements IAsegurable {

    private String name;

    public VetCare(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public double calcularPrimaSeguro() {
        return 5000000;
    }

    @Override
    public String obtenerNumeroPoliza() {
        return "POL-CLI-" + getName();
    }
}
