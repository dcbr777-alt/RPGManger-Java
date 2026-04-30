import java.util.ArrayList;

import rpgmanager.model.*;
import rpgmanager.interfaces.*;

public class Batalla {

    public static void main(String[] args) {

        ArrayList<Personaje> heroes = new ArrayList<>();

        Guerrero g = new Guerrero("Thorin", 3);
        Mago m = new Mago("Gandalf", 5);
        Arquero a = new Arquero("Legolas", 4);

        heroes.add(g);
        heroes.add(m);
        heroes.add(a);

        // Equipar items
        g.equiparItem("Espada Legendaria");
        a.equiparItem("Arco Élfico");

        Personaje orco = new Guerrero("Orco", 2);

        int turno = 1;

        while (orco.estaVivo()) {

            System.out.println("\n===== Turno " + turno + " =====");

            for (Personaje h : heroes) {

                if (!orco.estaVivo()) break;

                // Ataque normal
                h.atacar(orco);

                // Habilidad especial
                if (h instanceof Habilidoso) {
                    Habilidoso hab = (Habilidoso) h;
                    hab.usarHabilidadEspecial(orco);
                }

                // Curación
                if (h instanceof Sanador) {
                    Sanador s = (Sanador) h;
                    s.sanar(h);
                }
            }

            turno++;
        }

        System.out.println("\n💀 El orco fue derrotado en " + turno + " turnos");

        System.out.println("\n📊 Estado final:");
        for (Personaje h : heroes) {
            System.out.println(h);
        }
    }
}