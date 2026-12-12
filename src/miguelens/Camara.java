package miguelens;

public class Camara extends EquipoFotografico {

    private int resolucion;
    private String tipoSensor;


    public Camara() {
}

    public Camara(String codigo, String marca, String modelo, String estado, int resolucion, String tipoSensor) {
        super(codigo, marca, modelo, estado);
        this.resolucion = resolucion;
        this.tipoSensor = tipoSensor;
    }

    public int getResolucion() {
        return resolucion;
    }

    public void setResolucion(int resolucion) {
        this.resolucion = resolucion;
    }

    public String getTipoSensor() {
        return tipoSensor;
    }

    public void setTipoSensor(String tipoSensor) {
        this.tipoSensor = tipoSensor;
    }


@Override
    public double calcularValorDiario() {
        return 15000 + (500 * resolucion);
}



}

