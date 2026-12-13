package miguelens;

public class Camara extends EquipoFotografico {

    private int resolucion;
    private String tipoSensor;


    public Camara() {
}

    public Camara(String codigo, String marca, String modelo, String estado, int resolucion, String tipoSensor) {
        super(codigo, marca, modelo, estado);
        setResolucion(resolucion);
        setTipoSensor(tipoSensor);
    }

    public int getResolucion() {
        return resolucion;
    }

    public void setResolucion(int resolucion) {
        if (resolucion < 12 || resolucion > 60) {
            throw new IllegalArgumentException("La resolucion debe estar entre 12 y 60 megapixeles");
        }
        this.resolucion = resolucion;
    }

    public String getTipoSensor() {
        return tipoSensor;
    }

    public void setTipoSensor(String tipoSensor) {
        if(tipoSensor == null
                || (!tipoSensor.equals("APS-C")
                && !tipoSensor.equals("Full Frame")
                && !tipoSensor.equals("Micro Cuatro Tercios"))){
                    throw new IllegalArgumentException("Tipo de sensor no valido");
                }
        this.tipoSensor = tipoSensor;
    }


@Override
    public double calcularValorDiario() {
        return 15000 + (500 * resolucion);
}



}

