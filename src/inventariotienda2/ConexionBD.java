package inventariotienda2;

import java.sql.*;

public class ConexionBD {
    protected static Connection conexion;
    private static String url = "jdbc:mysql://localhost:3306/InventarioAbarrotes";
    private static String user = "administrador";
    private static String pass = "Carlos";
    private static String user2 = "empleado";

    public static Connection conectar() {
        try {
            if (conexion == null || conexion.isClosed()) {
                conexion = DriverManager.getConnection(url, user, pass);
            }
        } catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos: " + e.getMessage());
        }
        return conexion;
    }
    
    public static Connection conectarEmpleado() {
        try {
            if (conexion == null || conexion.isClosed()) {
                conexion = DriverManager.getConnection(url, user2, pass);
            }
        } catch (SQLException e) {
            System.out.println("Error al conectar a la base de datos: " + e.getMessage());
        }
        return conexion;
    }
}