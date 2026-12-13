package miguelens;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String rut;
    private String nombre;
    private String apellido;
    private String telefono;
    private String correoElectronico;
    private ArrayList<EquipoFotografico> equipos = new ArrayList<>();

    public Cliente() {
    }

    public Cliente(String rut, String nombre, String apellido, String telefono, String correoElectronico) {
        setRut(rut);
        setNombre(nombre);
        setApellido(apellido);
        setTelefono(telefono);
        setCorreoElectronico(correoElectronico);
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        if (rut == null || rut.trim().isEmpty()) {
            throw new IllegalArgumentException("El RUT no puede estar vacio");
        }
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        if (apellido == null || apellido.trim().isEmpty()) {
            throw new IllegalArgumentException("El apellido no puede estar vacio");
        }
        this.apellido = apellido;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            throw new IllegalArgumentException("El telefono no puede estar vacio");
        }
        this.telefono = telefono;
    }

    public String getCorreoElectronico() {
        return correoElectronico;
    }

    public void setCorreoElectronico(String correoElectronico) {
        if (correoElectronico == null || correoElectronico.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo no puede estar vacio");
        }
        this.correoElectronico = correoElectronico;
    }

    public void agregarEquipo(EquipoFotografico equipo) {
        if (equipo == null) {
            throw new IllegalArgumentException("El equipo no puede ser nulo");
        }

        if (equipos.size() >= 5) {
            throw new IllegalArgumentException("El equipo no puede tener mas de 5 equipos");
        }

        equipos.add(equipo);
    }

    public boolean quitarEquipo(EquipoFotografico equipo) {
        return equipos.remove(equipo);
    }


    public int getCantidadEquipos() {
        return equipos.size();
    }

    public double calcularValorConDescuento(EquipoFotografico equipo) {
        double valor = equipo.calcularValorDiario();

        if (equipos.size() >= 3) {
            valor = valor *0.9;
        }

        return valor;
    }

    public List<EquipoFotografico> getEquipos() {
        return List.copyOf(equipos);
    }




}
