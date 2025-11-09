package org.example.personajes;

import org.example.interfaces.IMaestroFuego;
import org.example.interfaces.ISabio;

public class Iroh extends MaestroUnElemento implements IMaestroFuego, ISabio {

    public Iroh(){
        super("Iroh", "Fuego", "Filosofando");
    }

    @Override
    public void controlarFuego() {
        System.out.println("Yo controlo el fuego");
    }

    @Override
    public void darConsejoFilosofico() {
        System.out.println("<En la vida hay algo peor que el fracaso: el no haber intentado nada>");
    }

    @Override
    public void atacar() {
        System.out.println("Yo soy Iroh y te ataco");
    }
}
