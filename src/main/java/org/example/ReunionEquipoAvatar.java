package org.example;

import org.example.interfaces.*;
import org.example.personajes.*;

import java.util.ArrayList;
import java.util.List;

public class ReunionEquipoAvatar {

    public static void main(String[] args){

        List<Personaje> equipoAvatar = new ArrayList<>();
        Aang aang= new Aang();
        equipoAvatar.add(aang);
        Katara katara = new Katara();
        equipoAvatar.add(katara);
        Sokka sokka = new Sokka();
        equipoAvatar.add(sokka);
        Toph toph  = new Toph();
        equipoAvatar.add(toph);
        Zuko zuko = new Zuko();
        equipoAvatar.add(zuko);
        Iroh iroh = new Iroh();
        equipoAvatar.add(iroh);

        for(Personaje p: equipoAvatar){
            p.presentacion();

            if(p instanceof IEstratega) {
                IEstratega estratega= (IEstratega) p;
                estratega.planearBatalla();
            }
            if(p instanceof ISabio) {
                ISabio sabio= (ISabio) p;
                sabio.darConsejoFilosofico();
            }
            if(p instanceof IMaestroAgua) {
                IMaestroAgua agua= (IMaestroAgua) p;
                agua.controlarAgua();
            }
            if(p instanceof IMaestroTierra){
                IMaestroTierra tierra= (IMaestroTierra) p;
                tierra.controlarTierra();
            }
            if(p instanceof IMaestroFuego){
                IMaestroFuego fuego= (IMaestroFuego) p;
                fuego.controlarFuego();
            }
            if(p instanceof IMaestroAire){
                IMaestroAire aire= (IMaestroAire) p;
                aire.controlarAire();
            }
        }
    }
}
