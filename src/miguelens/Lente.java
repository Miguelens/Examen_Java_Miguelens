package miguelens;

public class Lente extends EquipoFotografico {
    private int distanciaFocalMaxima;
    private double aperturaMaxima;

    public Lente() {
    }

    public Lente(String codigo, String marca, String modelo, String estado, int distanciaFocalMaxima, double aperturaMaxima) {
        super(codigo, marca, modelo, estado);
        this.distanciaFocalMaxima = distanciaFocalMaxima;
        this.aperturaMaxima = aperturaMaxima;
    }

    public int getDistanciaFocalMaxima() {
        return distanciaFocalMaxima;
    }

    public void setDistanciaFocalMaxima(int distanciaFocalMaxima) {
        this.distanciaFocalMaxima = distanciaFocalMaxima;
    }

    public double getAperturaMaxima() {
        return aperturaMaxima;
    }

    public void setAperturaMaxima(double aperturaMaxima) {
        this.aperturaMaxima = aperturaMaxima;
    }

    @Override
    public double calcularValorDiario() {
        return 8000 + (100 * distanciaFocalMaxima);
    }


}
