package miguelens.dao.impl;

import miguelens.Camara;
import miguelens.EquipoFotografico;
import miguelens.Lente;
import miguelens.conexion.ConexionBD;
import miguelens.dao.EquipoDAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EquipoDAOImpl implements EquipoDAO {

    @Override
    public void insertar(EquipoFotografico equipo) throws SQLException {

        String tipo;
        String prefijo;

        if (equipo instanceof Camara) {
            tipo = "CAMARA";
            prefijo = "EQ_CAM_";
        } else if (equipo instanceof Lente) {
            tipo = "LENTE";
            prefijo = "EQ_LEN_";
        } else {
            throw new IllegalArgumentException("Tipo de equipo no válido");
        }

        String sqlCodigo =
                "SELECT COALESCE(MAX(CAST(SUBSTRING(codigo, 8) AS UNSIGNED)), 0) + 1 AS siguiente "
                        + "FROM equipo WHERE tipo_equipo = ?";

        String sqlEquipo =
                "INSERT INTO equipo (codigo, tipo_equipo, marca, modelo, estado) "
                        + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conexion = ConexionBD.obtenerConexion()) {

            conexion.setAutoCommit(false);

            try {
                int siguiente;

                try (PreparedStatement sentencia = conexion.prepareStatement(sqlCodigo)) {
                    sentencia.setString(1, tipo);

                    try (ResultSet resultado = sentencia.executeQuery()) {
                        resultado.next();
                        siguiente = resultado.getInt("siguiente");
                    }
                }

                String codigo = prefijo + String.format("%04d", siguiente);

                try (PreparedStatement sentencia = conexion.prepareStatement(sqlEquipo)) {
                    sentencia.setString(1, codigo);
                    sentencia.setString(2, tipo);
                    sentencia.setString(3, equipo.getMarca());
                    sentencia.setString(4, equipo.getModelo());
                    sentencia.setString(5, equipo.getEstado());
                    sentencia.executeUpdate();
                }

                if (equipo instanceof Camara) {

                    Camara camara = (Camara) equipo;

                    String sqlCamara =
                            "INSERT INTO camara (codigo, resolucion, tipo_sensor) "
                                    + "VALUES (?, ?, ?)";

                    try (PreparedStatement sentencia = conexion.prepareStatement(sqlCamara)) {
                        sentencia.setString(1, codigo);
                        sentencia.setInt(2, camara.getResolucion());
                        sentencia.setString(3, camara.getTipoSensor());
                        sentencia.executeUpdate();
                    }

                } else {

                    Lente lente = (Lente) equipo;

                    String sqlLente =
                            "INSERT INTO lente (codigo, distancia_focal_maxima, apertura_maxima) "
                                    + "VALUES (?, ?, ?)";

                    try (PreparedStatement sentencia = conexion.prepareStatement(sqlLente)) {
                        sentencia.setString(1, codigo);
                        sentencia.setInt(2, lente.getDistanciaFocalMaxima());
                        sentencia.setDouble(3, lente.getAperturaMaxima());
                        sentencia.executeUpdate();
                    }
                }

                conexion.commit();
                equipo.setCodigo(codigo);

            } catch (SQLException | RuntimeException e) {
                conexion.rollback();
                throw e;
            }
        }
    }

    @Override
    public List<EquipoFotografico> listarTodos() throws SQLException {

        List<EquipoFotografico> equipos = new ArrayList<>();

        String sql =
                "SELECT e.codigo, e.tipo_equipo, e.marca, e.modelo, e.estado, "
                        + "c.resolucion, c.tipo_sensor, "
                        + "l.distancia_focal_maxima, l.apertura_maxima "
                        + "FROM equipo e "
                        + "LEFT JOIN camara c ON e.codigo = c.codigo "
                        + "LEFT JOIN lente l ON e.codigo = l.codigo "
                        + "ORDER BY e.codigo";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {

            while (resultado.next()) {

                EquipoFotografico equipo;

                if ("CAMARA".equals(resultado.getString("tipo_equipo"))) {

                    Camara camara = new Camara();
                    camara.setResolucion(resultado.getInt("resolucion"));
                    camara.setTipoSensor(resultado.getString("tipo_sensor"));
                    equipo = camara;

                } else {

                    Lente lente = new Lente();
                    lente.setDistanciaFocalMaxima(
                            resultado.getInt("distancia_focal_maxima"));
                    lente.setAperturaMaxima(
                            resultado.getDouble("apertura_maxima"));
                    equipo = lente;
                }

                equipo.setCodigo(resultado.getString("codigo"));
                equipo.setMarca(resultado.getString("marca"));
                equipo.setModelo(resultado.getString("modelo"));
                equipo.setEstado(resultado.getString("estado"));

                equipos.add(equipo);
            }
        }

        return equipos;
    }

    @Override
    public boolean actualizar(EquipoFotografico equipo) throws SQLException {

        String sqlEquipo =
                "UPDATE equipo SET marca = ?, modelo = ?, estado = ? WHERE codigo = ?";

        try (Connection conexion = ConexionBD.obtenerConexion()) {

            conexion.setAutoCommit(false);

            try {
                int filas;

                try (PreparedStatement sentencia = conexion.prepareStatement(sqlEquipo)) {
                    sentencia.setString(1, equipo.getMarca());
                    sentencia.setString(2, equipo.getModelo());
                    sentencia.setString(3, equipo.getEstado());
                    sentencia.setString(4, equipo.getCodigo());

                    filas = sentencia.executeUpdate();
                }

                if (filas == 0) {
                    conexion.rollback();
                    return false;
                }

                if (equipo instanceof Camara) {

                    Camara camara = (Camara) equipo;

                    String sqlCamara =
                            "UPDATE camara SET resolucion = ?, tipo_sensor = ? WHERE codigo = ?";

                    try (PreparedStatement sentencia = conexion.prepareStatement(sqlCamara)) {
                        sentencia.setInt(1, camara.getResolucion());
                        sentencia.setString(2, camara.getTipoSensor());
                        sentencia.setString(3, camara.getCodigo());

                        if (sentencia.executeUpdate() == 0) {
                            throw new SQLException("No se encontraron los datos de la cámara");
                        }
                    }

                } else if (equipo instanceof Lente) {

                    Lente lente = (Lente) equipo;

                    String sqlLente =
                            "UPDATE lente SET distancia_focal_maxima = ?, apertura_maxima = ? "
                                    + "WHERE codigo = ?";

                    try (PreparedStatement sentencia = conexion.prepareStatement(sqlLente)) {
                        sentencia.setInt(1, lente.getDistanciaFocalMaxima());
                        sentencia.setDouble(2, lente.getAperturaMaxima());
                        sentencia.setString(3, lente.getCodigo());

                        if (sentencia.executeUpdate() == 0) {
                            throw new SQLException("No se encontraron los datos del lente");
                        }
                    }
                }

                conexion.commit();
                return true;

            } catch (SQLException | RuntimeException e) {
                conexion.rollback();
                throw e;
            }
        }
    }

    @Override
    public boolean eliminar(String codigo) throws SQLException {

        String sql = "DELETE FROM equipo WHERE codigo = ?";

        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {

            sentencia.setString(1, codigo);

            return sentencia.executeUpdate() > 0;
        }
    }
}