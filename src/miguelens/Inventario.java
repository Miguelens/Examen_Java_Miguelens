package miguelens;

import java.util.ArrayList;

public class Inventario {

    private ArrayList<EquipoFotografico> equipos = new ArrayList<>();

    public void agregarEquipo(EquipoFotografico equipo){
        if (equipo == null) {
            throw new IllegalArgumentException("agregar equipo no puede estar vacio");
        }

        int cantidadCamaras = 0;
        int cantidadLentes = 0;


        for (EquipoFotografico actual : equipos){
            if (actual instanceof Camara){
                cantidadCamaras++;
            } else if (actual instanceof Lente){
                cantidadLentes++;
            }
        }

        if (equipo instanceof Camara && cantidadCamaras >= 10){
            throw new IllegalArgumentException("El inventario no puede tener mas de 10 camaras");
        }

        if (equipo instanceof Lente && cantidadLentes >= 15){
            throw new IllegalArgumentException("El inventario no puede tener mas de 15 Lentes");
        }

    equipos.add(equipo);
    }

    public int getCantidadEquipos(){
        return equipos.size();
    }




}
