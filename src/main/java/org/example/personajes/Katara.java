package org.example.personajes;

import org.example.interfaces.IMaestroAgua;

public class Katara extends MaestroUnElemento implements IMaestroAgua {

    public Katara(){
        super("Katara","Agua"," enojada ");
    }

    @Override
    public void atacar(){
        System.out.println("Yo soy Katara y te ataco");
    }

    @Override
    public void controlarAgua() {
        atacar();
        System.out.println("Yo controlo el agua");
    }
}
