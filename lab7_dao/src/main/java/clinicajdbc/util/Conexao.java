package clinicajdbc.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
    public static Connection conectar() throws SQLException {
        String url = "jdbc:postgresql://aws-1-us-east-1.pooler.supabase.com:5432/postgres?sslmode=require";
        String user = "postgres.autwpickzlyxsviiwajf";
        String password = "Matheus22534503";
        return DriverManager.getConnection(url, user, password);
    }
}