package miguelens.repository;
import miguelens.dao.ClienteEquipoDAO;
import miguelens.dao.impl.ClienteEquipoDAOImpl;
import java.sql.SQLException;
import java.util.List;

public class ClienteEquipoRepository {

    private final ClienteEquipoDAO dao = new ClienteEquipoDAOImpl();

    public void asignarEquipo(String rut, String codigo) {
        try {
            dao.asignarEquipo(rut, codigo);
        } catch (SQLException e) {
            throw new RuntimeException("Error al asignar el equipo", e);
        }
    }

    public List<String> listarCodigosPorCliente(String rut) {
        try {
            return dao.listarCodigosPorCliente(rut);
        } catch (SQLException e) {
            throw new RuntimeException("Error al consultar los equipos", e);
        }
    }

    public boolean quitarEquipo(String rut, String codigo) {
        try {
            return dao.quitarEquipo(rut, codigo);
        } catch (SQLException e) {
            throw new RuntimeException("Error al quitar el equipo", e);
        }
    }
}