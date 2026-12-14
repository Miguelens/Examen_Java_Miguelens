package miguelens.dao;

import java.sql.SQLException;
import java.util.List;

public interface ClienteEquipoDAO {

    void asignarEquipo(String rutCliente, String codigoEquipo) throws SQLException;

    List<String> listarCodigosPorCliente(String rutCliente) throws SQLException;

    boolean quitarEquipo(String rutCliente, String codigoEquipo) throws SQLException;
}