package com.prophet.gestordechaves.persistence.dao;

import com.prophet.gestordechaves.business.model.Laboratorio;
import com.prophet.gestordechaves.persistence.infra.ConexaoMySQL;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LaboratorioDAO {

    public List<Laboratorio> listarTodos() {
        List<Laboratorio> lista = new ArrayList<>();
        String sql = "SELECT * FROM laboratorios";

        try (Connection conn = ConexaoMySQL.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Laboratorio lab = new Laboratorio(
                    rs.getString("nome"),
                    rs.getBoolean("disponivel")
                );
                lab.setId(rs.getInt("id"));
                lista.add(lab);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar laboratórios: " + e.getMessage());
        }

        return lista;
    }

    public void atualizarDisponibilidade(int idLab, boolean disponivel) {
        String sql = "UPDATE laboratorios SET disponivel = ? WHERE id = ?";

        try (Connection conn = ConexaoMySQL.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setBoolean(1, disponivel);
            stmt.setInt(2, idLab);

            stmt.executeUpdate();

        } catch (SQLException e) {
            System.out.println("Erro ao atualizar disponibilidade: " + e.getMessage());
        }
    }
    
    public Laboratorio pegarLab(String id){
        
        String sql = "Select nome,disponivel from laboratorios where id = ?";
        
        try (Connection conn = ConexaoMySQL.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, id);
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                //System.out.println("Uma linha");
                System.out.println(rs.getString("nome"));
                //System.out.println(rs.getInt("disponivel"));
                System.out.println("id:"+id);
                
                return new Laboratorio(rs.getString("nome"), rs.getBoolean("disponivel"));
            
            }
            else{
                
            }
            
        
        }
        catch (SQLException e) {
            System.out.println("Erro ao autenticar: " + e.getMessage());
        }

        return null;
    }
}
