package org.example.personajes;

import org.example.interfaces.IMaestroAgua;
import org.example.interfaces.IMaestroAire;
import org.example.interfaces.IMaestroFuego;
import org.example.interfaces.IMaestroTierra;

public class Aang extends Personaje implements IMaestroAgua, IMaestroAire, IMaestroTierra, IMaestroFuego {

    private boolean estadoAvatar;

    public Aang(){
        super("Aang", "Aire del Este", "feliz");
    }

    @Override
    public void controlarAgua() {
        if(estadoAvatar){
            System.out.println("Agua Control, con todo el poder de mis vidas pasadas");
        }else{
            System.out.println("Agua Control");
        }
    }

    @Override
    public void controlarAire() {
        if(estadoAvatar){
            System.out.println("Aire Control, con todo el poder de mis vidas pasadas");
        }else{
            System.out.println("Aire Control");
        }
    }

    @Override
    public void controlarFuego() {
        if(estadoAvatar){
            System.out.println("Fuego Control, con todo el poder de mis vidas pasadas");
        }else{
            System.out.println("Fuego Control");
        }
    }

    @Override
    public void controlarTierra() {
        if(estadoAvatar){
            System.out.println("Tierra Control, con todo el poder de mis vidas pasadas");
        }else{
            System.out.println("Tierra Control");
        }
    }


    public void setEstadoAvatar(boolean estado){estadoAvatar = estado;}
    public boolean getEstadoAvatar(){return estadoAvatar;}
}
