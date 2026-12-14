
package miguelens.repository;

import miguelens.Cliente;
import miguelens.dao.ClienteDAO;
import miguelens.dao.impl.ClienteDAOImpl;
import java.sql.SQLException;
import java.util.List;

public class ClienteRepository {

    private final ClienteDAO clienteDAO;

    public ClienteRepository() {
        this.clienteDAO = new ClienteDAOImpl();

    }

    public void registrar(Cliente cliente) {
        try {
            clienteDAO.insertar(cliente);
        } catch (SQLException e) {
            throw new RuntimeException("Error al registrar el cliente", e);
        }
    }

    public List<Cliente> listarTodos() {
        try {
            return clienteDAO.listarTodos();
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar los clientes", e);
        }


    }

    public boolean actualizar(String rutOriginal, Cliente cliente) {
        try {
            return clienteDAO.actualizar(rutOriginal, cliente);
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar el cliente", e);
        }
    }



    public boolean eliminar(String rut) {
        try {
            return clienteDAO.eliminar(rut);
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar el cliente", e);
        }
    }
}
