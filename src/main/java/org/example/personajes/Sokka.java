package org.example.personajes;

import org.example.interfaces.IEstratega;

public class Sokka extends Personaje implements IEstratega {

    private boolean tengoBoomerang;

    public Sokka(){
        super("Soka", "Agua", "enojado");
        tengoBoomerang = true;
    }

    public void setTengoBoomerang(boolean tengoBoomerang){
        this.tengoBoomerang= tengoBoomerang ;
    }
    public boolean getTengoBoomerang(){
        return tengoBoomerang;
    }

    public String toString(){
        return "Yo soy "+nombre+" de la nacion "+nacion+" y mi estado: "+estadoAnimo;
    }

    @Override
    public void planearBatalla() {
        System.out.println("Estoy planeando la batalla");
    }
}
