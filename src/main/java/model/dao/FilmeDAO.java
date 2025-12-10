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
import model.bean.Filme;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FilmeDAO {

    public void create(Filme f) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement(
                "INSERT INTO Filme (titulo, genero, duracao, classificacao) VALUES (?, ?, ?, ?)"
            );
            stmt.setString(1, f.getTitulo());
            stmt.setString(2, f.getGenero());
            stmt.setInt(3, f.getDuracao());
            stmt.setString(4, f.getClassificacao());
            stmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao salvar filme: " + e.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }

    public List<Filme> read() {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        List<Filme> filmes = new ArrayList<>();

        try {
            stmt = con.prepareStatement("SELECT * FROM Filme");
            rs = stmt.executeQuery();

            while (rs.next()) {
                Filme f = new Filme();
                f.setId_filme(rs.getInt("id_filme"));
                f.setTitulo(rs.getString("titulo"));
                f.setGenero(rs.getString("genero"));
                f.setDuracao(rs.getInt("duracao"));
                f.setClassificacao(rs.getString("classificacao"));
                filmes.add(f);
            }

        } catch (SQLException e) {
            System.err.println("Erro ao listar filmes: " + e.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return filmes;
    }

    public Filme read(int id) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;
        ResultSet rs = null;

        try {
            stmt = con.prepareStatement("SELECT * FROM Filme WHERE id_filme = ?");
            stmt.setInt(1, id);
            rs = stmt.executeQuery();

            if (rs.next()) {
                Filme f = new Filme();
                f.setId_filme(rs.getInt("id_filme"));
                f.setTitulo(rs.getString("titulo"));
                f.setGenero(rs.getString("genero"));
                f.setDuracao(rs.getInt("duracao"));
                f.setClassificacao(rs.getString("classificacao"));
                return f;
            }

        } catch (SQLException e) {
            System.err.println("Erro ao buscar filme por ID: " + e.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt, rs);
        }

        return null;
    }
    
    public void update(Filme f) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement(
                "UPDATE Filme SET titulo = ?, genero = ?, duracao = ?, classificacao = ? WHERE id_filme = ?"
            );
            stmt.setString(1, f.getTitulo());
            stmt.setString(2, f.getGenero()); 
            stmt.setInt(3, f.getDuracao()); 
            stmt.setString(4, f.getClassificacao());
            stmt.setInt(5, f.getId_filme()); 

            stmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar filme: " + e.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
        public void destroy(Filme f) {
        Connection con = Conexao.getConexao();
        PreparedStatement stmt = null;

        try {
            stmt = con.prepareStatement(
                "DELETE FROM Filme WHERE id_filme = ?"
            );
            stmt.setInt(1, f.getId_filme());

            stmt.executeUpdate();

        } catch (SQLException e) {
            System.err.println("Erro ao excluir filme: " + e.getMessage());
        } finally {
            Conexao.fecharConexao(con, stmt);
        }
    }
}