package com.ubo.apirest.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    private static final String URL = "jdbc:mysql://localhost:3306/hestiaplaces";
    private static final String USER = "root"; // reemplaza con tu usuario MySQL
    private static final String PASS = "";     // reemplaza con tu contraseña

    
    public static Connection getConexion() {
    try {
        Class.forName("com.mysql.cj.jdbc.Driver"); 

        Connection con = DriverManager.getConnection(URL, USER, PASS);
        System.out.println("Conexión establecida con la base de datos Hestiaplaces");
        return con;
    } catch (Exception e) {
        System.out.println("Error al conectar con la base de datos: " + e.getMessage());
        return null;
    }
}
}


