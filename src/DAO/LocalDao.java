/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import agenda.entidades.Local;
import interfaces.ICRUDlocal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import utils.ConectaDB;

public class LocalDao implements ICRUDlocal {

    private static final String SELECT = "SELECT id, nome, endereco, nomeresponsavel, emailresponsavel, celularresponsavel FROM tb_locais";

    @Override
    public Local inserir(Local lc) {
        String sql = "INSERT INTO tb_locais (nome, endereco, nomeresponsavel, emailresponsavel, celularresponsavel) VALUES (?, ?, ?, ?, ?)";
        try (Connection conexao = ConectaDB.getConexao();
                PreparedStatement stm = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preencherParametros(stm, lc);
            stm.executeUpdate();
            try (ResultSet rs = stm.getGeneratedKeys()) {
                if (rs.next()) {
                    lc.setId(rs.getInt(1));
                }
            }
            return lc;
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao cadastrar local. " + ex.getMessage(), ex);
        }
    }

    @Override
    public Local alterar(Local lc) {
        String sql = "UPDATE tb_locais SET nome = ?, endereco = ?, nomeresponsavel = ?, emailresponsavel = ?, celularresponsavel = ? WHERE id = ?";
        try (Connection conexao = ConectaDB.getConexao();
                PreparedStatement stm = conexao.prepareStatement(sql)) {
            preencherParametros(stm, lc);
            stm.setInt(6, lc.getId());
            return stm.executeUpdate() > 0 ? lc : null;
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao alterar local. " + ex.getMessage(), ex);
        }
    }

    @Override
    public void deletar(int id) {
        String sql = "DELETE FROM tb_locais WHERE id = ?";
        try (Connection conexao = ConectaDB.getConexao();
                PreparedStatement stm = conexao.prepareStatement(sql)) {
            stm.setInt(1, id);
            if (stm.executeUpdate() == 0) {
                throw new IllegalStateException("Local não encontrado.");
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao deletar local. " + ex.getMessage(), ex);
        }
    }

    @Override
    public Local consultar(int id) {
        try (Connection conexao = ConectaDB.getConexao();
                PreparedStatement stm = conexao.prepareStatement(SELECT + " WHERE id = ?")) {
            stm.setInt(1, id);
            try (ResultSet rs = stm.executeQuery()) {
                return rs.next() ? lerRegistro(rs) : null;
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao buscar local. " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Local> consultar() {
        List<Local> registros = new ArrayList<>();
        try (Connection conexao = ConectaDB.getConexao();
                PreparedStatement stm = conexao.prepareStatement(SELECT + " ORDER BY id");
                ResultSet rs = stm.executeQuery()) {
            while (rs.next()) {
                registros.add(lerRegistro(rs));
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao listar locais. " + ex.getMessage(), ex);
        }
        return registros;
    }

    private void preencherParametros(PreparedStatement stm, Local lc) throws SQLException {
        stm.setString(1, lc.getNome());
        stm.setString(2, lc.getEndereco());
        stm.setString(3, lc.getNomeResponsavel());
        stm.setString(4, lc.getEmailResponsavel());
        stm.setString(5, lc.getCelularResponsavel());
    }

    private Local lerRegistro(ResultSet rs) throws SQLException {
        Local lc = new Local();
        lc.setId(rs.getInt("id"));
        lc.setNome(rs.getString("nome"));
        lc.setEndereco(rs.getString("endereco"));
        lc.setNomeResponsavel(rs.getString("nomeresponsavel"));
        lc.setEmailResponsavel(rs.getString("emailresponsavel"));
        lc.setCelularResponsavel(rs.getString("celularresponsavel"));
        return lc;
    }
}
