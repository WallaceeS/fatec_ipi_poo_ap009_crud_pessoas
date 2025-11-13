package br.gov.sp.cps.fatecipiranga.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionFactory {
    private static String host = "pg-1bd6e54d-wallacesilvadesouzaa-3cb5.e.aivencloud.com";
    private static String port = "26934"; 
    private static String user = "avnadmin";
    private static String password = "";
    private static String database = "defaultdb";

    static Connection getConnection() {
        try {
            String url = String.format("jdbc:postgresql://%s:%s/%s", host, port, database);
            Connection conexao = DriverManager.getConnection(url, user, password);
            return conexao;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void main(String argas[]) {
        Connection conexao = getConnection();
        if (conexao != null) {
            System.out.println("Conectou!");
        } else {
            System.out.println("Não conectou!");
        }
    }

}
