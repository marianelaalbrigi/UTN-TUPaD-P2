
package tpiprogramacionii.config;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import org.mariadb.jdbc.Driver;


public class DataBaseConnection {
    private static final String URL = "jdbc:mariadb://localhost:3306/tpintegrador"; // Cambiar por nuestra DB
    private static final String USER = "root";
    private static final String PASSWORD = ""; // dejar vacío si no pusieron contraseña en XAMPP
    
   static {
        try {
            // Carga del driver JDBC de MariaDB
            Class.forName("org.mariadb.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Error: no se encontró el driver JDBC", e);
        }
    }
   
   public static Connection getConnection() throws SQLException {
       //valida que las credenciales no estén vacías
       if(URL==null || URL.isEmpty() || USER==null || USER.isEmpty() || PASSWORD==null || PASSWORD.isEmpty()){
           throw new SQLException("Ingreso de datos inválidos o incompletos.");
       }
       return DriverManager.getConnection(URL, USER, PASSWORD);
   }
}
