package com.prophet.gestordechaves.persistence.dao;

import com.prophet.gestordechaves.business.model.Registro;
import com.prophet.gestordechaves.business.model.Usuario;
import com.prophet.gestordechaves.business.model.Laboratorio;
import com.prophet.gestordechaves.persistence.infra.ConexaoMySQL;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RegistroDAO {

    public boolean registrarSolicitacao(Registro registro,int idLab) {
        String sql = "INSERT INTO registros (id_usuario_solicitante, id_laboratorio, hora_solicitacao) VALUES (?, ?, ?)";

        try (Connection conn = ConexaoMySQL.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            System.out.println("AQUIII: "+registro.getLaboratorio().getId());
            stmt.setInt(1, registro.getSolicitante().getId());
            stmt.setInt(2, idLab);
            stmt.setTimestamp(3, Timestamp.valueOf(registro.getHoraSolicitacao()));

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao registrar solicitação: " + e.getMessage());
            return false;
        }
    }

    public boolean registrarDevolucao(Registro registro, int idL) {
        String sql = "UPDATE registros SET id_usuario_devolvedor = ?, hora_devolucao = ? WHERE id_laboratorio = ?";
        registro.setHoraDevolucao(LocalDateTime.now());
        try (Connection conn = ConexaoMySQL.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, registro.getSolicitante().getId());
            stmt.setTimestamp(2, Timestamp.valueOf(registro.getHoraDevolucao()));
            stmt.setInt(3,idL);

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao registrar devolução: " + e.getMessage());
            return false;
        }
    }
public List<Registro> listarTodos() {
    List<Registro> registros = new ArrayList<>();

    String sql = """
        SELECT r.id, r.hora_solicitacao, r.hora_devolucao,
               l.id AS lab_id, l.nome AS lab_nome, l.disponivel AS lab_disponivel,
               u1.id AS solicitante_id, u1.nome AS solicitante_nome,
               u2.id AS devolvedor_id, u2.nome AS devolvedor_nome
        FROM registros r
        JOIN laboratorios l ON r.id_laboratorio = l.id
        JOIN usuarios u1 ON r.id_usuario_solicitante = u1.id
        LEFT JOIN usuarios u2 ON r.id_usuario_devolvedor = u2.id
        ORDER BY r.hora_solicitacao DESC
    """;

    try (Connection conn = ConexaoMySQL.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {
            // Laboratório
            Laboratorio lab = new Laboratorio(
                    rs.getString("lab_nome"),
                    rs.getBoolean("lab_disponivel")
            );
            lab.setId(rs.getInt("lab_id"));

            // Solicitante
            Usuario solicitante = new Usuario();
            solicitante.setId(rs.getInt("solicitante_id"));
            solicitante.setNome(rs.getString("solicitante_nome"));

            // Registro
            Registro registro = new Registro(
                    solicitante,
                    lab,
                    rs.getTimestamp("hora_solicitacao").toLocalDateTime()
            );
            registro.setId(rs.getInt("id"));

            // Devolução (opcional)
            Timestamp devolucao = rs.getTimestamp("hora_devolucao");
            if (devolucao != null) {
                Usuario devolvedor = new Usuario();
                devolvedor.setId(rs.getInt("devolvedor_id"));
                devolvedor.setNome(rs.getString("devolvedor_nome"));
                registro.setDevolvedor(devolvedor);
                registro.setHoraDevolucao(devolucao.toLocalDateTime());
            }

            registros.add(registro);
        }

    } catch (SQLException e) {
        System.out.println("Erro ao listar registros: " + e.getMessage());
    }

    return registros;
}
    
    public boolean chaveDisponivel(String nomeLaboratorio) {
    String sql = "SELECT * FROM registros WHERE id_laboratorio = ? AND hora_devolucao IS NULL";

    try (Connection conn = ConexaoMySQL.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {
         
        stmt.setString(1, nomeLaboratorio);
        ResultSet rs = stmt.executeQuery();

        
        return !rs.next(); 
    } catch (SQLException e) {
        e.printStackTrace();
        return false; 
    }
}
    

}
