package miguelens;

import java.util.List;
import java.util.ArrayList;

public class Inventario {

    private ArrayList<EquipoFotografico> equipos = new ArrayList<>();

    private int contadorCamaras = 0;
    private int contadorLentes = 0;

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
        if (!(equipo instanceof Camara) && !(equipo instanceof Lente)) {
            throw new IllegalArgumentException("Tipo de equipo no valido");
        }

        if (equipo instanceof Camara && cantidadCamaras >= 10){
            throw new IllegalArgumentException("El inventario no puede tener mas de 10 camaras");
        }

        if (equipo instanceof Lente && cantidadLentes >= 15){
            throw new IllegalArgumentException("El inventario no puede tener mas de 15 Lentes");
        }
        if (equipo instanceof Camara) {
            contadorCamaras++;
            equipo.setCodigo(String.format("EQ_CAM_%04d", contadorCamaras));

        } else if (equipo instanceof Lente) {
            contadorLentes++;
            equipo.setCodigo(String.format("EQ_LEN_%04d", contadorLentes));
        }
    equipos.add(equipo);
    }

    public int getCantidadEquipos(){
        return equipos.size();
    }

    public List<EquipoFotografico> getEquipos(){
        return List.copyOf(equipos);
    }


}
