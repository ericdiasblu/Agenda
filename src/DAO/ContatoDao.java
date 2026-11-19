/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import agenda.entidades.Contato;
import interfaces.ICRUDcontato;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import utils.ConectaDB;
import java.sql.SQLException;
import java.sql.PreparedStatement;

public class ContatoDao implements ICRUDcontato {
    

    @Override
    public Contato inserir(Contato ct) { 
        try {
            String sql = "insert into tb_contatos(nome,email,celular) values (?,?,?)";
            
            PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);
            
            stm.setString(1, ct.getNome());
            stm.setString(2, ct.getEmail());
            stm.setString(3, ct.getCelular());
            
            stm.execute();
            
            JOptionPane.showMessageDialog(null, "Contato cadastrado com sucesso");
                    
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, ex.getMessage());
        }
        return null; 
    }

    @Override
    public Contato alterar(Contato ct) {
        return null;   
    }

    @Override
    public void deletar(int id) {
        
    }

    @Override
    public Contato consultar(int id) {
        return null;
    }

    @Override
    public List<Contato> consultar() {
        return null;
    }   
}
