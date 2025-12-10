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
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Alimentos;

public class AlimentosDAO {

    public void create(Alimentos a) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "INSERT INTO alimentos(nome, preco, descricao) VALUES (?,?,?)";
            stmt = con.prepareStatement(query);
            stmt.setString(1, a.getNome());
            stmt.setDouble(2, a.getPreco());
            stmt.setString(3, a.getDescricao());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Alimento cadastrado com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Alimento. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public ArrayList<Alimentos> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Alimentos> lista = new ArrayList<>();

        try {
            String query = "SELECT * FROM alimentos";
            stmt = con.prepareStatement(query);
            rs = stmt.executeQuery();

            while(rs.next()) {
                Alimentos a = new Alimentos();
                a.setId_alimento(rs.getInt("id_alimento"));
                a.setNome(rs.getString("nome"));
                a.setPreco(rs.getDouble("preco"));
                a.setDescricao(rs.getString("descricao"));

                lista.add(a);
            }

            return lista;
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Alimentos. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    public Alimentos read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            String query = "SELECT * FROM alimentos WHERE id_alimento = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);

            rs = stmt.executeQuery();

            if(rs.next()) {
                Alimentos a = new Alimentos();
                a.setId_alimento(rs.getInt("id_alimento"));
                a.setNome(rs.getString("nome"));
                a.setPreco(rs.getDouble("preco"));
                a.setDescricao(rs.getString("descricao"));

                return a;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Alimento. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    public void update(Alimentos a) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "UPDATE alimentos "
                    + "SET nome = ?, preco = ?, descricao = ? "
                    + "WHERE id_alimento = ?";
            stmt = con.prepareStatement(query);
            stmt.setString(1, a.getNome());
            stmt.setDouble(2, a.getPreco());
            stmt.setString(3, a.getDescricao());
            stmt.setInt(4, a.getId_alimento());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Alimento editado com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar Alimento. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public void destroy(Alimentos a) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM alimentos WHERE id_alimento = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, a.getId_alimento());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Alimento excluído com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Alimento. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
