/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model.dao;

/**
 *
 * @author cicil
 */

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Ingresso;
import model.bean.Sessao;

public class IngressoDAO {

    public void create(Ingresso i) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "INSERT INTO ingresso(id_sessao, assento, data_compra, nome_cliente, email_cliente, telefone_cliente) "
                    + "VALUES (?,?,?,?,?,?)";
            stmt = con.prepareStatement(query);

            stmt.setInt(1, i.getSessao().getId_sessao());
            stmt.setString(2, i.getAssento());
            stmt.setTimestamp(3, i.getData_compra());
            stmt.setString(4, i.getNome_cliente());
            stmt.setString(5, i.getEmail_cliente());
            stmt.setString(6, i.getTelefone_cliente());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Ingresso cadastrado com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Ingresso. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public ArrayList<Ingresso> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Ingresso> lista = new ArrayList<>();

        try {
            String query = "SELECT * FROM ingresso";
            stmt = con.prepareStatement(query);
            rs = stmt.executeQuery();

            while(rs.next()) {
                Ingresso i = new Ingresso();

                i.setId_ingresso(rs.getInt("id_ingresso"));

                // Associação com Sessão (FK)
                Sessao sessao = new SessaoDAO().read(rs.getInt("id_sessao"));
                i.setSessao(sessao);

                i.setAssento(rs.getString("assento"));
                i.setData_compra(rs.getTimestamp("data_compra"));
                i.setNome_cliente(rs.getString("nome_cliente"));
                i.setEmail_cliente(rs.getString("email_cliente"));
                i.setTelefone_cliente(rs.getString("telefone_cliente"));

                lista.add(i);
            }

            return lista;
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Ingressos. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    public Ingresso read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            String query = "SELECT * FROM ingresso WHERE id_ingresso = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);

            rs = stmt.executeQuery();

            if(rs.next()) {
                Ingresso i = new Ingresso();

                i.setId_ingresso(rs.getInt("id_ingresso"));

                Sessao sessao = new SessaoDAO().read(rs.getInt("id_sessao"));
                i.setSessao(sessao);

                i.setAssento(rs.getString("assento"));
                i.setData_compra(rs.getTimestamp("data_compra"));
                i.setNome_cliente(rs.getString("nome_cliente"));
                i.setEmail_cliente(rs.getString("email_cliente"));
                i.setTelefone_cliente(rs.getString("telefone_cliente"));

                return i;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Ingresso. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    public void update(Ingresso i) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "UPDATE ingresso SET "
                    + "id_sessao = ?, assento = ?, data_compra = ?, nome_cliente = ?, "
                    + "email_cliente = ?, telefone_cliente = ? "
                    + "WHERE id_ingresso = ?";

            stmt = con.prepareStatement(query);

            stmt.setInt(1, i.getSessao().getId_sessao());
            stmt.setString(2, i.getAssento());
            stmt.setTimestamp(3, i.getData_compra());
            stmt.setString(4, i.getNome_cliente());
            stmt.setString(5, i.getEmail_cliente());
            stmt.setString(6, i.getTelefone_cliente());
            stmt.setInt(7, i.getId_ingresso());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Ingresso editado com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar Ingresso. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public void delete(Ingresso i) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM ingresso WHERE id_ingresso = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, i.getId_ingresso());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Ingresso excluído com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Ingresso. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}

