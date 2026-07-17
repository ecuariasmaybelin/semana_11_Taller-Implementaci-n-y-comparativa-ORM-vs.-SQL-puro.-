package com.taller.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase encargada de gestionar la conexion a la base de datos PostgreSQL.
 * Utiliza exclusivamente JDBC sin ningun framework.
 */
public class ConexionBD {

    private static final String URL = "jdbc:postgresql://localhost:5432/taller_orm";
    private static final String USUARIO = "postgres";
    private static final String CONTRASENA = "2222";

    static {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Error al cargar el driver de PostgreSQL", e);
        }
    }

    /**
     * Obtiene una conexion activa a la base de datos.
     * @return Connection object
     * @throws SQLException si no se puede establecer la conexion
     */
    public static Connection obtenerConexion() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }
}
