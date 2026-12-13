package miguelens;

public abstract class EquipoFotografico {

    private String codigo;
    private String marca;
    private String modelo;
    private String estado;

    public EquipoFotografico() {
    }

    public EquipoFotografico(String codigo, String marca, String modelo, String estado) {
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        setEstado(estado);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null
        || (!estado.equals("Disponible")
        && !estado.equals("Reservado")
        && !estado.equals("Arrendado")
        && !estado.equals("Mantencion"))) {
            throw new IllegalArgumentException("estado no valido");
        }
        this.estado = estado;
    }


    public abstract double calcularValorDiario();




}
