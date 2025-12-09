/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.prophet.gestordechaves.business.service;

import com.prophet.gestordechaves.business.model.Usuario;
import com.prophet.gestordechaves.persistence.dao.UsuarioDAO;
import java.sql.SQLException;

/**
 *
 * @author rober
 */
public class UsuarioService {
    UsuarioDAO usuDAO = new UsuarioDAO();
    
    public Usuario pegarUsuario(String nome, String matriculaTXT) throws Exception{
        try{
                return usuDAO.pegarUsuario(nome, matriculaTXT);
            
        }catch (SQLException e){
            return null;
            
        }
    }
    public boolean cadastrarUsuario(String nome, String matricula, String email, String senha, String tipo) throws SQLException{
        System.out.println(nome);
        Usuario u = new Usuario();
        u.setNome(nome);
        u.setMatricula(matricula);
        u.setEmail(email);
        u.setSenha(senha);
        u.setTipo(tipo);

        usuDAO.salvar(u);
        return true;       
    }
    
}
