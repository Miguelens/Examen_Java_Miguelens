
package miguelens.repository;

import miguelens.EquipoFotografico;
import miguelens.dao.EquipoDAO;
import miguelens.dao.impl.EquipoDAOImpl;
import miguelens.Camara;
import miguelens.Lente;
import java.sql.SQLException;
import java.util.List;

public class EquipoRepository {

    private final EquipoDAO equipoDAO;

    public EquipoRepository() {
        this.equipoDAO = new EquipoDAOImpl();
    }

    public void registrar(EquipoFotografico equipo) {
        try {
            List<EquipoFotografico> equipos = equipoDAO.listarTodos();

            long cantidadCamaras = equipos.stream()
                    .filter(e -> e instanceof Camara)
                    .count();

            long cantidadLentes = equipos.stream()
                    .filter(e -> e instanceof Lente)
                    .count();

            if (equipo instanceof Camara && cantidadCamaras >= 10) {
                throw new IllegalArgumentException(
                        "El inventario no puede superar las 10 cámaras."
                );
            }

            if (equipo instanceof Lente && cantidadLentes >= 15) {
                throw new IllegalArgumentException(
                        "El inventario no puede superar los 15 lentes."
                );
            }

            equipoDAO.insertar(equipo);

        } catch (SQLException e) {
            throw new RuntimeException("Error al registrar el equipo", e);
        }
    }

    public List<EquipoFotografico> listarTodos() {
        try {
            return equipoDAO.listarTodos();
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar los equipos", e);
        }
    }

    public boolean actualizar(EquipoFotografico equipo) {
        try {
            return equipoDAO.actualizar(equipo);
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar el equipo", e);
        }
    }

    public boolean eliminar(String codigo) {
        try {
            return equipoDAO.eliminar(codigo);
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar el equipo", e);
        }
    }
}
