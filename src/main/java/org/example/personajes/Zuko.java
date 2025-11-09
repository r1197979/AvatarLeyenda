package org.example.personajes;

import org.example.interfaces.IMaestroFuego;

public class Zuko extends MaestroUnElemento implements IMaestroFuego {

    public Zuko(){
        super("Zuko", "Fuego", "pensativo");
    }

    @Override
    public void atacar() {
        System.out.println("Yo soy Zuko y te ataco");
    }

    @Override
    public void controlarFuego() {
        System.out.println("Yo controlo el Fuego");
    }
}
