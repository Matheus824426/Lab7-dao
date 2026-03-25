package clinicajdbc.util;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class CriarTabelas {

    public static void criar() {
        String sqlPaciente = "CREATE TABLE IF NOT EXISTS paciente (" +
                "id SERIAL PRIMARY KEY, " +
                "nome VARCHAR(255), " +
                "data_nascimento DATE)";

        String sqlProntuario = "CREATE TABLE IF NOT EXISTS prontuario (" +
                "id SERIAL PRIMARY KEY, " +
                "paciente_id INTEGER UNIQUE REFERENCES paciente(id), " +
                "historico_medico TEXT)";

        try (Connection conn = Conexao.conectar();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sqlPaciente);
            stmt.execute(sqlProntuario);
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao criar tabelas: " + e.getMessage());
        }
    }
}
