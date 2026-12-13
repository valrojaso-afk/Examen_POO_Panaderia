package cl.duoc.panaderia.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    private static final String USUARIO = "ADMIN";
    private static final String CLAVE = "Santi.2015";
    private static final String SERVICIO = "bdpoo_low";
    private static final String WALLET = "C:/Users/Usuario/IdeaProjects/Examen_POO_Panaderia/Wallet_BDPOO (1)";


    public static Connection conectar() throws SQLException {
        System.setProperty("oracle.net.tns_admin", WALLET);
        String url = "jdbc:oracle:thin:@" + SERVICIO;
        return DriverManager.getConnection(url, USUARIO, CLAVE);
    }

}
