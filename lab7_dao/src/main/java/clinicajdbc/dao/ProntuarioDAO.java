package clinicajdbc.dao;

import clinicajdbc.model.Prontuario;
import clinicajdbc.util.Conexao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProntuarioDAO {

    public void inserir(Prontuario prontuario) {
        String sql = "INSERT INTO prontuario (paciente_id, historico_medico) VALUES (?, ?) RETURNING id";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, prontuario.getPacienteId());
            stmt.setString(2, prontuario.getHistoricoMedico());

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                prontuario.setId(rs.getInt("id"));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao inserir prontuario: " + e.getMessage());
        }
    }

    public List<Prontuario> listar() {
        List<Prontuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM prontuario ORDER BY id";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Prontuario prontuario = new Prontuario();
                prontuario.setId(rs.getInt("id"));
                prontuario.setPacienteId(rs.getInt("paciente_id"));
                prontuario.setHistoricoMedico(rs.getString("historico_medico"));
                lista.add(prontuario);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar prontuarios: " + e.getMessage());
        }

        return lista;
    }

    public Prontuario buscarPorId(int id) {
        String sql = "SELECT * FROM prontuario WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Prontuario prontuario = new Prontuario();
                prontuario.setId(rs.getInt("id"));
                prontuario.setPacienteId(rs.getInt("paciente_id"));
                prontuario.setHistoricoMedico(rs.getString("historico_medico"));
                return prontuario;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar prontuario: " + e.getMessage());
        }

        return null;
    }

    public Prontuario buscarPorPacienteId(int pacienteId) {
        String sql = "SELECT * FROM prontuario WHERE paciente_id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, pacienteId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Prontuario prontuario = new Prontuario();
                prontuario.setId(rs.getInt("id"));
                prontuario.setPacienteId(rs.getInt("paciente_id"));
                prontuario.setHistoricoMedico(rs.getString("historico_medico"));
                return prontuario;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar prontuario por paciente: " + e.getMessage());
        }

        return null;
    }

    public boolean atualizar(Prontuario prontuario) {
        String sql = "UPDATE prontuario SET paciente_id = ?, historico_medico = ? WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, prontuario.getPacienteId());
            stmt.setString(2, prontuario.getHistoricoMedico());
            stmt.setInt(3, prontuario.getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar prontuario: " + e.getMessage());
        }
    }

    public boolean excluir(int id) {
        String sql = "DELETE FROM prontuario WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException("Erro ao excluir prontuario: " + e.getMessage());
        }
    }
}
