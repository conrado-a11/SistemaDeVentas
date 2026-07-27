package conexion;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion {

    public static Connection conectar() {
        try {
            Connection cn = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bd_sistemas_ventas?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC",
                "root",
                "conrado"
            );
            return cn;
        } catch (Exception e) {
            System.out.println("❌ Error de conexión: " + e.getMessage());
        }
        return null;
    }
}
