package miguelens.dao.impl;

import miguelens.conexion.ConexionBD;
import miguelens.dao.ClienteEquipoDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteEquipoDAOImpl implements ClienteEquipoDAO {

    @Override
    public void asignarEquipo(String rutCliente, String codigoEquipo)
            throws SQLException {

        String sql = "INSERT INTO cliente_equipo (rut_cliente, codigo_equipo) VALUES (?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, rutCliente);
            sentencia.setString(2, codigoEquipo);
            sentencia.executeUpdate();
        }
    }

    @Override
    public List<String> listarCodigosPorCliente(String rutCliente)
            throws SQLException {

        List<String> codigos = new ArrayList<>();
        String sql = "SELECT codigo_equipo FROM cliente_equipo WHERE rut_cliente = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, rutCliente);

            try (ResultSet resultado = sentencia.executeQuery()) {
                while (resultado.next()) {
                    codigos.add(resultado.getString("codigo_equipo"));
                }
            }
        }

        return codigos;
    }

    @Override
    public boolean quitarEquipo(String rutCliente, String codigoEquipo)
            throws SQLException {

        String sql = "DELETE FROM cliente_equipo WHERE rut_cliente = ? AND codigo_equipo = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, rutCliente);
            sentencia.setString(2, codigoEquipo);

            return sentencia.executeUpdate() > 0;
        }
    }
}