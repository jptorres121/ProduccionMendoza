package app.database;

import app.models.Obra;
import java.util.ArrayList;
import java.util.List;

public class BaseDatosSimulada {

    public static List<Obra> obras = new ArrayList<>();

    static {

        obras.add(new Obra(1,"Satanás","Mario Mendoza",45000,10));
        obras.add(new Obra(2,"Akasha","Mario Mendoza",38000,8));
        obras.add(new Obra(3,"Scorpio City","Mario Mendoza",42000,6));
        obras.add(new Obra(4,"La melancolía de los feos","Mario Mendoza",39000,7));
        obras.add(new Obra(5,"Relato de un asesino","Mario Mendoza",41000,5));

    }

    // METODO PARA OBTENER TODAS LAS OBRAS
    public static List<Obra> getObras(){
        return obras;
    }

}