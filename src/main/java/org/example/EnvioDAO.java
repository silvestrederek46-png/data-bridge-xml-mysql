package org.example;
import java.sql.*;
import java.util.List;

public class EnvioDAO {
    // Asume que tienes una clase ConexionBD que te devuelve la Connection
    public boolean insertarEnvios(List<Envio> envios) {
        String sql = "INSERT INTO envios (codigo, origen, destino) VALUES (?, ?, ?)";

        try (Connection con = ConexionBD.abrir()) {

            // Desactivar autocommit para iniciar transacción manual
            con.setAutoCommit(false);

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                for (Envio e : envios) {
                    ps.setString(1, e.getCodigo());
                    ps.setString(2, e.getOrigen());
                    ps.setString(3, e.getDestino());
                    ps.executeUpdate();
                }

                // Si el bucle termina sin errores, confirmamos todos los inserts a la vez
                con.commit();
                return true;

            } catch (SQLException ex) {
                // Si falla un registro, revertimos toda la transacción
                con.rollback();
                System.out.println("Error SQL. Se aplicó Rollback: " + ex.getMessage());
                return false;
            }

        } catch (SQLException e) {
            System.out.println("Error de conexión: " + e.getMessage());
            return false;
        }
    }
}