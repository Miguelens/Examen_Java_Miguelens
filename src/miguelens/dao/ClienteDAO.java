package miguelens.dao;

import miguelens.Cliente;
import java.sql.SQLException;
import java.util.List;

public interface ClienteDAO {

    void insertar(Cliente cliente) throws SQLException;

    List<Cliente> listarTodos() throws SQLException;

    boolean actualizar(String rutOriginal, Cliente cliente) throws SQLException;

    boolean eliminar(String rut) throws SQLException;
}