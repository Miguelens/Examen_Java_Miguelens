package miguelens.dao;

import miguelens.EquipoFotografico;
import java.sql.SQLException;
import java.util.List;

public interface EquipoDAO {

    void insertar(EquipoFotografico equipo) throws SQLException;

    List<EquipoFotografico> listarTodos() throws SQLException;

    boolean actualizar(EquipoFotografico equipo) throws SQLException;

    boolean eliminar(String codigo) throws SQLException;
}