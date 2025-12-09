package com.prophet.gestordechaves.business.service;

import com.prophet.gestordechaves.persistence.dao.UsuarioDAO;
import com.prophet.gestordechaves.business.model.Usuario;

public class LoginService {

    private UsuarioDAO usuarioDAO;

    public LoginService() {
        this.usuarioDAO = new UsuarioDAO();
    }

    public Usuario autenticar(String email, String senha) {
        return usuarioDAO.autenticar(email, senha);
    }
}
