package model.dao;

import conexao.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import model.bean.Sessao;
import model.bean.Filme;
import model.bean.Ingresso;

public class SessaoDAO {

    public void create(Sessao s) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "INSERT INTO sessao(id_filme, numero_sala, capacidade_sala, sala, horario, preco) "
                    + "VALUES (?,?,?,?,?,?)";

            stmt = con.prepareStatement(query);

            stmt.setInt(1, s.getFilme().getId_filme());
            stmt.setInt(2, s.getNumero_sala());
            stmt.setInt(3, s.getCapacidade_sala());
            stmt.setString(4, s.getSala());
            stmt.setTimestamp(5, s.getHorario());
            stmt.setDouble(6, s.getPreco());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Sessão cadastrada com sucesso!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao cadastrar Sessão. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public ArrayList<Sessao> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;
        ArrayList<Sessao> lista = new ArrayList<>();

        try {
            String query = "SELECT * FROM sessao";
            stmt = con.prepareStatement(query);
            rs = stmt.executeQuery();

            while (rs.next()) {
                Sessao s = new Sessao();
                s.setId_sessao(rs.getInt("id_sessao"));

                // Buscar filme via FK
                Filme filme = new FilmeDAO().read(rs.getInt("id_filme"));
                s.setFilme(filme);

                s.setNumero_sala(rs.getInt("numero_sala"));
                s.setCapacidade_sala(rs.getInt("capacidade_sala"));
                s.setSala(rs.getString("sala"));
                s.setHorario(rs.getTimestamp("horario"));
                s.setPreco(rs.getDouble("preco"));

                lista.add(s);
            }

            return lista;

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao consultar Sessões. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    public Sessao read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            String query = "SELECT * FROM sessao WHERE id_sessao = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();

            if (rs.next()) {
                Sessao s = new Sessao();
                s.setId_sessao(rs.getInt("id_sessao"));

                Filme filme = new FilmeDAO().read(rs.getInt("id_filme"));
                s.setFilme(filme);

                s.setNumero_sala(rs.getInt("numero_sala"));
                s.setCapacidade_sala(rs.getInt("capacidade_sala"));
                s.setSala(rs.getString("sala"));
                s.setHorario(rs.getTimestamp("horario"));
                s.setPreco(rs.getDouble("preco"));

                return s;
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao buscar Sessão. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }

    public void update(Sessao s) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "UPDATE sessao SET "
                    + "id_filme = ?, numero_sala = ?, capacidade_sala = ?, sala = ?, "
                    + "horario = ?, preco = ? "
                    + "WHERE id_sessao = ?";

            stmt = con.prepareStatement(query);

            stmt.setInt(1, s.getFilme().getId_filme());
            stmt.setInt(2, s.getNumero_sala());
            stmt.setInt(3, s.getCapacidade_sala());
            stmt.setString(4, s.getSala());
            stmt.setTimestamp(5, s.getHorario());
            stmt.setDouble(6, s.getPreco());
            stmt.setInt(7, s.getId_sessao());

            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Sessão editada com sucesso!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao editar Sessão. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public void delete(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            String query = "DELETE FROM sessao WHERE id_sessao = ?";
            stmt = con.prepareStatement(query);
            stmt.setInt(1, id);
            stmt.executeUpdate();

            JOptionPane.showMessageDialog(null, "Sessão removida com sucesso!");
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Falha ao remover Sessão. Erro: " + ex.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public void delete(Sessao minhaSessao) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void delete(Ingresso meuIngresso) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
