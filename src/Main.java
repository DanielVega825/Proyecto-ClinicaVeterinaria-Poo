import model.animales.Animal;

import java.util.ArrayList;
import java.util.List;
import model.animales.*;
import model.clinica.VetCare;
import model.interfaces.IAsegurable;
import model.personas.Persona;

public class Main {
    public static void main(String args[]) {
        Persona daniel =  new Persona("Daniel");
        List<Animal> animals = new ArrayList<>();
        List<IAsegurable> asegurables = new ArrayList<>();

        VetCare clinica = new VetCare("VetCare");
        asegurables.add(clinica);

        Animal scroom = new Perros("Scroom", (byte) 3, daniel, "Criollo");
        Animal nowi = new Gatos("Nowi", (byte) 5, daniel, false);
        Animal piolin = new Aves("Piolin", (byte) 3, daniel, 100.34);
        //Conejo nuevo
        Animal conejo = new Conejo("Conejo", (byte) 2,  daniel);

        animals.add(scroom);
        asegurables.add((Perros) scroom);
        animals.add(nowi);
        asegurables.add((Gatos) nowi);
        animals.add(piolin);
        animals.add(conejo);

        ((Perros) scroom).registrarVacuna("Rabia");
        ((Perros) scroom).registrarVacuna("Tetano");

        ((Gatos) nowi).registrarVacuna("Rabia");



        //Cuantos animales estan vacunados
        animals.forEach( e -> {
            System.out.println(e.imprimirFicha());
            if (e instanceof Perros p) {
                String vacunastr = String.join(", ", p.getVacunas());
                System.out.println(p.getName() + " Tiene " + p.getVacunaAplicadas() + " Vacunas y son: " + vacunastr);

            } else if (e instanceof Gatos g) {
                String vacunastr = String.join(", ", g.getVacunas());
                System.out.println(g.getName() + " Tiene " + g.getVacunaAplicadas() + " Vacunas y son: " + vacunastr);
            }
        });

        System.out.println("\n\n--------------------------------------------\n\n");

        //Polizas
        asegurables.forEach( e -> {
            System.out.println(e.obtenerNumeroPoliza());
            System.out.println(e.calcularPrimaSeguro());
        });




    }
}
