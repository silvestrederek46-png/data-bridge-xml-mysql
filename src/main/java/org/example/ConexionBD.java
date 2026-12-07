package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {
    public static Connection abrir() throws SQLException {

        String url = "jdbc:mysql://localhost:3306/logistica";
        String usuario = "root";
        String password = "Su_contraseña"; //Introduzca su contraseña SQL para que la conexión pueda darse...

        return DriverManager.getConnection(url, usuario, password);
    }
}