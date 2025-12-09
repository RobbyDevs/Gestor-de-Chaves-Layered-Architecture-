/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.prophet.gestordechaves.business.service;

import com.prophet.gestordechaves.business.model.Registro;
import com.prophet.gestordechaves.persistence.dao.RegistroDAO;
import java.util.List;

/**
 *
 * @author rober
 */
public class RegistroService {
    private RegistroDAO registroDAO = new RegistroDAO();
    
    public List<Registro> listarTodos(){
        RegistroDAO regDAO = new RegistroDAO();
        return regDAO.listarTodos();
        
    }
 
}

