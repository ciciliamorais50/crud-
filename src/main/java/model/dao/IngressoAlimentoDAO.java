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
import model.bean.IngressoAlimento;
import model.bean.Ingresso;
import model.bean.Alimentos;

public class IngressoAlimentoDAO {

    public void create(IngressoAlimento ia) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "INSERT INTO ingresso_alimento(id_ingresso, id_alimento, quantidade) VALUES (?,?,?)";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, ia.getIngresso().getId_ingresso());
            stmt.setInt(2, ia.getAlimento().getId_alimento());
            stmt.setInt(3, ia.getQuantidade());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Ingresso_Alimento cadastrado com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Ingresso_Alimento. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public ArrayList<IngressoAlimento> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<IngressoAlimento> lista = new ArrayList<>();

        try {
            String query = "SELECT * FROM ingresso_alimento";
            stmt = con.prepareStatement(query);
            rs = stmt.executeQuery();

            while(rs.next()) {
                IngressoAlimento ia = new IngressoAlimento();

                // Criando objetos associados
                Ingresso ingresso = new IngressoDAO().read(rs.getInt("id_ingresso"));
                Alimentos alimento = new AlimentosDAO().read(rs.getInt("id_alimento"));

                ia.setIngresso(ingresso);
                ia.setAlimento(alimento);
                ia.setQuantidade(rs.getInt("quantidade"));

                lista.add(ia);
            }

            return lista;
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Ingresso_Alimento. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    public IngressoAlimento read(int idIngresso, int idAlimento) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            String query = "SELECT * FROM ingresso_alimento WHERE id_ingresso = ? AND id_alimento = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, idIngresso);
            stmt.setInt(2, idAlimento);

            rs = stmt.executeQuery();

            if(rs.next()) {
                IngressoAlimento ia = new IngressoAlimento();

                Ingresso ingresso = new IngressoDAO().read(rs.getInt("id_ingresso"));
                Alimentos alimento = new AlimentosDAO().read(rs.getInt("id_alimento"));

                ia.setIngresso(ingresso);
                ia.setAlimento(alimento);
                ia.setQuantidade(rs.getInt("quantidade"));

                return ia;
            }
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Ingresso_Alimento. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    public void update(IngressoAlimento ia) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "UPDATE ingresso_alimento "
                         + "SET quantidade = ? "
                         + "WHERE id_ingresso = ? AND id_alimento = ?";
            stmt = con.prepareStatement(query);

            stmt.setInt(1, ia.getQuantidade());
            stmt.setInt(2, ia.getIngresso().getId_ingresso());
            stmt.setInt(3, ia.getAlimento().getId_alimento());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Ingresso_Alimento editado com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar Ingresso_Alimento. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public void destroy(IngressoAlimento ia) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM ingresso_alimento WHERE id_ingresso = ? AND id_alimento = ?";
            stmt = con.prepareStatement(query);

            stmt.setInt(1, ia.getIngresso().getId_ingresso());
            stmt.setInt(2, ia.getAlimento().getId_alimento());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Ingresso_Alimento excluído com sucesso!");
        }
        catch(SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao excluir Ingresso_Alimento. Erro: " + ex.getMessage());
        }
        finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}
