/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import agenda.entidades.Contato;
import interfaces.ICRUDcontato;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import utils.ConectaDB;

public class ContatoDao implements ICRUDcontato {

    private static final String SELECT = "SELECT id, nome, email, celular FROM tb_contatos";

    @Override
    public Contato inserir(Contato ct) {
        String sql = "INSERT INTO tb_contatos (nome, email, celular) VALUES (?, ?, ?)";
        try (Connection conexao = ConectaDB.getConexao();
                PreparedStatement stm = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preencherParametros(stm, ct);
            stm.executeUpdate();
            try (ResultSet rs = stm.getGeneratedKeys()) {
                if (rs.next()) {
                    ct.setId(rs.getInt(1));
                }
            }
            return ct;
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao cadastrar contato. " + ex.getMessage(), ex);
        }
    }

    @Override
    public Contato alterar(Contato ct) {
        String sql = "UPDATE tb_contatos SET nome = ?, email = ?, celular = ? WHERE id = ?";
        try (Connection conexao = ConectaDB.getConexao();
                PreparedStatement stm = conexao.prepareStatement(sql)) {
            preencherParametros(stm, ct);
            stm.setInt(4, ct.getId());
            return stm.executeUpdate() > 0 ? ct : null;
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao alterar contato. " + ex.getMessage(), ex);
        }
    }

    @Override
    public void deletar(int id) {
        String sql = "DELETE FROM tb_contatos WHERE id = ?";
        try (Connection conexao = ConectaDB.getConexao();
                PreparedStatement stm = conexao.prepareStatement(sql)) {
            stm.setInt(1, id);
            if (stm.executeUpdate() == 0) {
                throw new IllegalStateException("Contato não encontrado.");
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao deletar contato. " + ex.getMessage(), ex);
        }
    }

    @Override
    public Contato consultar(int id) {
        try (Connection conexao = ConectaDB.getConexao();
                PreparedStatement stm = conexao.prepareStatement(SELECT + " WHERE id = ?")) {
            stm.setInt(1, id);
            try (ResultSet rs = stm.executeQuery()) {
                return rs.next() ? lerRegistro(rs) : null;
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao buscar contato. " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Contato> consultar() {
        List<Contato> registros = new ArrayList<>();
        try (Connection conexao = ConectaDB.getConexao();
                PreparedStatement stm = conexao.prepareStatement(SELECT + " ORDER BY id");
                ResultSet rs = stm.executeQuery()) {
            while (rs.next()) {
                registros.add(lerRegistro(rs));
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao listar contatos. " + ex.getMessage(), ex);
        }
        return registros;
    }

    private void preencherParametros(PreparedStatement stm, Contato ct) throws SQLException {
        stm.setString(1, ct.getNome());
        stm.setString(2, ct.getEmail());
        stm.setString(3, ct.getCelular());
    }

    private Contato lerRegistro(ResultSet rs) throws SQLException {
        Contato ct = new Contato();
        ct.setId(rs.getInt("id"));
        ct.setNome(rs.getString("nome"));
        ct.setEmail(rs.getString("email"));
        ct.setCelular(rs.getString("celular"));
        return ct;
    }
}
