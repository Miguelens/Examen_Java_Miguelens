package miguelens;

public class Lente extends EquipoFotografico {
    private int distanciaFocalMaxima;
    private double aperturaMaxima;

    public Lente() {
    }

    public Lente(String codigo, String marca, String modelo, String estado, int distanciaFocalMaxima, double aperturaMaxima) {
        super(codigo, marca, modelo, estado);
        setDistanciaFocalMaxima(distanciaFocalMaxima);
        setAperturaMaxima(aperturaMaxima);
    }

    public int getDistanciaFocalMaxima() {
        return distanciaFocalMaxima;
    }

    public void setDistanciaFocalMaxima(int distanciaFocalMaxima) {
        if (distanciaFocalMaxima < 10 || distanciaFocalMaxima > 600) {
            throw new IllegalArgumentException("La distancia focal debe ser estar entre 10 y 600 mm");
        }
        this.distanciaFocalMaxima = distanciaFocalMaxima;
    }

    public double getAperturaMaxima() {
        return aperturaMaxima;
    }

    public void setAperturaMaxima(double aperturaMaxima) {
        if (aperturaMaxima < 1.2 || aperturaMaxima > 6.3) {
            throw new IllegalArgumentException("La apertura debe estar entre f/1.2 y f/6.3");
        }
        this.aperturaMaxima = aperturaMaxima;
    }

    @Override
    public double calcularValorDiario() {
        return 8000 + (100 * distanciaFocalMaxima);
    }


}
