
package main;


public class Main {


    public static void main(String[] args) {
        // Se crea un objeto llamado Conectar de la clase Conexion - DJDLA
        // Este objeto permitira utilizar los metodos de la clase Conexion - DJDLA
        Conexion Conectar = new Conexion();
        // Se llama el metodo getConnection() - DJDLA
        // Este metodo intenta establecer la conexion con la base de datos - DJDLA
        Conectar.getConnection();

    }
    
}
