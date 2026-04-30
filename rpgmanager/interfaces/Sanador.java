package rpgmanager.interfaces;

import rpgmanager.model.Personaje;

public interface Sanador {

    void sanar(Personaje obj);

    int getPotenciaSanacion();
}