/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import agenda.entidades.Compromisso;
import agenda.entidades.Contato;
import agenda.entidades.Local;
import interfaces.ICRUDcompromisso;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import utils.ConectaDB;

public class CompromissoDao implements ICRUDcompromisso {

    private static final String SELECT = """
            SELECT cm.id, cm.contato_id, cm.local_id, cm.data, cm.hora, cm.observacao,
                   ct.nome AS contato_nome, lc.nome AS local_nome
            FROM tb_compromissos cm
            JOIN tb_contatos ct ON ct.id = cm.contato_id
            JOIN tb_locais lc ON lc.id = cm.local_id
            """;

    @Override
    public Compromisso inserir(Compromisso cm) {
        String sql = "INSERT INTO tb_compromissos (contato_id, local_id, data, hora, observacao) VALUES (?, ?, ?, ?, ?)";
        try (Connection conexao = ConectaDB.getConexao();
                PreparedStatement stm = conexao.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            preencherParametros(stm, cm);
            stm.executeUpdate();
            try (ResultSet rs = stm.getGeneratedKeys()) {
                if (rs.next()) {
                    cm.setId(rs.getInt(1));
                }
            }
            return cm;
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao cadastrar compromisso. " + ex.getMessage(), ex);
        }
    }

    @Override
    public Compromisso alterar(Compromisso cm) {
        String sql = "UPDATE tb_compromissos SET contato_id = ?, local_id = ?, data = ?, hora = ?, observacao = ? WHERE id = ?";
        try (Connection conexao = ConectaDB.getConexao();
                PreparedStatement stm = conexao.prepareStatement(sql)) {
            preencherParametros(stm, cm);
            stm.setInt(6, cm.getId());
            return stm.executeUpdate() > 0 ? cm : null;
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao alterar compromisso. " + ex.getMessage(), ex);
        }
    }

    @Override
    public void deletar(int id) {
        String sql = "DELETE FROM tb_compromissos WHERE id = ?";
        try (Connection conexao = ConectaDB.getConexao();
                PreparedStatement stm = conexao.prepareStatement(sql)) {
            stm.setInt(1, id);
            if (stm.executeUpdate() == 0) {
                throw new IllegalStateException("Compromisso não encontrado.");
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao deletar compromisso. " + ex.getMessage(), ex);
        }
    }

    @Override
    public Compromisso consultar(int id) {
        try (Connection conexao = ConectaDB.getConexao();
                PreparedStatement stm = conexao.prepareStatement(SELECT + " WHERE cm.id = ?")) {
            stm.setInt(1, id);
            try (ResultSet rs = stm.executeQuery()) {
                return rs.next() ? lerRegistro(rs) : null;
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao buscar compromisso. " + ex.getMessage(), ex);
        }
    }

    @Override
    public List<Compromisso> consultar() {
        List<Compromisso> registros = new ArrayList<>();
        try (Connection conexao = ConectaDB.getConexao();
                PreparedStatement stm = conexao.prepareStatement(SELECT + " ORDER BY cm.id");
                ResultSet rs = stm.executeQuery()) {
            while (rs.next()) {
                registros.add(lerRegistro(rs));
            }
        } catch (SQLException ex) {
            throw new IllegalStateException("Erro ao listar compromissos. " + ex.getMessage(), ex);
        }
        return registros;
    }

    private void preencherParametros(PreparedStatement stm, Compromisso cm) throws SQLException {
        stm.setInt(1, cm.getContato().getId());
        stm.setInt(2, cm.getLocal().getId());
        stm.setObject(3, cm.getData());
        stm.setObject(4, cm.getHora());
        stm.setString(5, cm.getObservacao());
    }

    private Compromisso lerRegistro(ResultSet rs) throws SQLException {
        Compromisso cm = new Compromisso();
        cm.setId(rs.getInt("id"));
        Contato contato = new Contato();
        contato.setId(rs.getInt("contato_id"));
        contato.setNome(rs.getString("contato_nome"));
        cm.setContato(contato);

        Local local = new Local();
        local.setId(rs.getInt("local_id"));
        local.setNome(rs.getString("local_nome"));
        cm.setLocal(local);

        cm.setData(rs.getObject("data", LocalDate.class));
        cm.setHora(rs.getObject("hora", LocalTime.class));
        cm.setObservacao(rs.getString("observacao"));
        return cm;
    }
}
