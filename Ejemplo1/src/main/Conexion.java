package main;

// Importamos librerias - DJDLA
// DriverManager permite establecer la conexion con la base de datos - DJDLA
import java.sql.DriverManager;
// Connection representa la conexion activa entre Java y MySQL  - DJDLA
import java.sql.Connection;
// SQLException permite manejar errores relacionados con la base de datos - DJDLA
import java.sql.SQLException;

// Declaracion de la clase Conexion - DJDLA
// Esta clase se encargará de conectar Java con MySQL - DJDLA
public class Conexion {

    // Variable que almacena el usuario de MySQL - DJDLA
    // Nuestro gestor tiene el usuario de root - DJDLA
    private static String User = "root";
    // Variable que almacena la contraseña del usuario del MySQL - DJDLA
    private static String Password = "123456789";
    /*
    Variable que almacena la URL de conexion a la base de datos  - DJDLA
    jdbc:mysql:// indica que se usara MySQL - DJDLA
    localhost indica que MySQL esta en la misma computadora - DJDLA
    3306 es el puerto por defecto de MySQL - DJDLA
    Ejemplo1 es el nombre de la base de datos - DJDLA
     */
    private static String Url = "jdbc:mysql://localhost:3306/Ejemplo1";

    /*
    Metodo publico llamado getConnection - DJDLA
    Devuelve un objeto de tipo Connection - DJDLA
    Este metodo intenta conectarse a la base de datos - DJDLA
     */
    public Connection getConnection() {
        // Se declara una variable llamada conx de tipo Connection - DJDLA
        // Se inicia con null porque todavia no existe una conexion - DJDLA
        Connection conx = null;
        // Bloque try - DJDLA
        // Aqui se coloca el codigo que puede generar un error - DJDLA
        try {
            /*
            DriverManager intenta establecer la conexion con MySQL - DJDLA
            Se envia tres datos: - DJDLA
            Url: Direccion de la base de datos  - DJDLA
            User: Usuario de MySQL - DJDLA
            Password: Contraseña configurada con WorkBench - DJDLA
             */
            conx = (Connection) DriverManager.getConnection(Url, User, Password);
            // Si la conexion fue exitosa - DJDLA
            System.out.println("Conexion establecida");
            // Bloque catch - DJDLA
            // Se ejecuta si ocurre un error al intentar conectarse a MySQL - DJDLA
        } catch (Exception e) {
            // Muestra un mensaje indicando que hubo error en la conexion - DJDLA
            System.out.println("Error en la conexion" + e);
        }
        // Devuelve la conexion - DJDLA
        // Si la conexion fue exitosa, devuelve el objeto conx - DJDLA
        // Si hubo algun error, devuelve null - DJDLA
        return conx;
    }
}