package rpgmanager.model;

import rpgmanager.interfaces.Habilidoso;
import rpgmanager.interfaces.Sanador;

public class Mago extends Personaje implements Habilidoso, Sanador {

    private int mana;
    private int manaMax;

    private int costoHabilidad = 25;
    private int potenciaSanacion = 30;

    public Mago(String nombre, int nivel) {
        super(nombre, nivel, 60 + nivel * 5);
        this.manaMax = 80 + nivel * 10;
        this.mana = manaMax;
    }

    @Override
    public void atacar(Personaje objetivo) {
        if (mana >= 20) {
            int dano = 25 + nivel * 5;
            mana -= 20;
            System.out.println(nombre + " lanza un hechizo!");
            objetivo.recibirDano(dano);
        } else {
            System.out.println(nombre + " no tiene suficiente mana");
        }
    }

    @Override
    public String getTipoPersonaje() {
        return "Mago";
    }

    // ===== Habilidoso =====

    @Override
    public void usarHabilidadEspecial(Personaje obj) {
        if (mana >= costoHabilidad) {
            System.out.println(nombre + " usa Bola de Fuego!");
            mana -= costoHabilidad;
            obj.recibirDano(40);
        } else {
            System.out.println(nombre + " no tiene mana para habilidad");
        }
    }

    @Override
    public int getCostoHabilidad() {
        return costoHabilidad;
    }

    @Override
    public String getNombreHabilidad() {
        return "Bola de Fuego";
    }

    // ===== Sanador =====

    @Override
    public void sanar(Personaje obj) {
        System.out.println(nombre + " sana a " + obj.nombre);
        obj.puntosVida += potenciaSanacion;

        if (obj.puntosVida > obj.puntosVidaMax) {
            obj.puntosVida = obj.puntosVidaMax;
        }
    }

    @Override
    public int getPotenciaSanacion() {
        return potenciaSanacion;
    }
}