package org.example.personajes;

import org.example.interfaces.IMaestroTierra;

public class Toph extends MaestroUnElemento implements IMaestroTierra {

    public Toph(){
        super("Toph", "Tierra", "triste");
    }

    @Override
    public void controlarTierra() {
        System.out.println("Yo controlo la Tierra");
    }

    @Override
    public void atacar() {
        System.out.println("Yo soy Toph y te ataco");
    }
}
