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
        cliente.agregarEquipo(new Camara());
        cliente.agregarEquipo(new Lente());
        System.out.println("Cantidad de equipos: " + cliente.getCantidadEquipos());

        System.out.println("Valor diario con descuento: " +
                cliente.calcularValorConDescuento(new Camara(
                        "EQ_CAM_0001", "Nikon", "D3200", "Disponible", 24, "APS-C"
                )));
        Inventario inventario = new Inventario();

        inventario.agregarEquipo(new Camara(
                "EQ_CAM_0001", "Nikon", "D3200",
                "Disponible", 24, "APS-C"
        ));

        System.out.println("Equipos en inventario: " + inventario.getCantidadEquipos());
    }

}