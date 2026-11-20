/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import agenda.entidades.Contato;
import agenda.entidades.Local;
import interfaces.ICRUDcontato;
import interfaces.ICRUDlocal;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import utils.ConectaDB;

/**
 *
 * @author eric_dias
 */
public class LocalDao implements ICRUDlocal {

    @Override
    public Local inserir(Local lc) {
                try {
        String sql = "insert into tb_locais(nome,endereco,nomeResponsavel,emailResponsavel,celularResponsavel) values (?,?,?,?,?)";

        PreparedStatement stm = ConectaDB.getConexao().prepareStatement(sql);

        stm.setString(1, lc.getNome());
        stm.setString(2, lc.getEndereco());
        stm.setString(3, lc.getNomeResponsavel());
        stm.setString(4, lc.getCelularResponsavel());
        stm.setString(5, lc.getEmailResponsavel());

        stm.execute();

        return lc;

    } catch (SQLException ex) {
        JOptionPane.showMessageDialog(null, ex.getMessage());
        return null; 
    }      
    }

    @Override
    public Local alterar(Local lc) {
        return null;
    }

    @Override
    public void deletar(int id) {
        
    }

    @Override
    public Local consultar(int id) {
        return null;
    }

    @Override
    public List<Local> consultar() {
        return null;
    }


    
}
