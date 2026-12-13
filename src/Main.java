import miguelens.Camara;
import miguelens.Cliente;
import miguelens.Lente;
import miguelens.Inventario;


public class Main {
    public static void main(String[] args) {

        Cliente cliente = new Cliente(
                "12.345.678-9",
                "Miguel",
                "Fuentes",
                "912345678",
                "miguel@ejemplo.cl"
        );
        Camara camara = new Camara("Nikon", "D3200", 24, "APS-C");
        Lente lente = new Lente("Tamron", "150-600mm", 600, 6.3);


        System.out.println("Valor diario con descuento: " +
                cliente.calcularValorConDescuento(camara));

        Inventario inventario = new Inventario();
        inventario.agregarEquipo(camara);
        inventario.agregarEquipo(lente);
        cliente.agregarEquipo(lente);
        cliente.agregarEquipo(camara);

        System.out.println("Cantidad de equipos: " + cliente.getCantidadEquipos());
        System.out.println("Equipos en inventario: " + inventario.getCantidadEquipos());

        System.out.println("Codigo de la camara: " + camara.getCodigo());

        System.out.println("Codigo del lente: " + lente.getCodigo());

    }

}