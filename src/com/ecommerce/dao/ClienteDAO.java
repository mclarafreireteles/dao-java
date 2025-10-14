/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author aluno
 */

package com.ecommerce.dao;

import com.ecommerce.modelo.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    /**
     * Obtém todos os clientes cadastrados no banco de dados.
     * @return Uma lista de objetos Cliente.
     */
    public List<Cliente> obterTodas() {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT id, nome, email, telefone FROM cliente ORDER BY nome";
        try (Connection conexao = ConexaoPostgreSQL.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Cliente cliente = new Cliente();
                cliente.setId(rs.getInt("id"));
                cliente.setNome(rs.getString("nome"));
                cliente.setEmail(rs.getString("email"));
                cliente.setTelefone(rs.getString("telefone"));
                clientes.add(cliente);
            }
        } catch (SQLException e) {
            System.err.println("Erro ao obter todos os clientes: " + e.getMessage());
        }
        return clientes;
    }

    /**
     * Obtém um cliente específico pelo seu identificador (ID).
     * @param id O ID do cliente a ser buscado.
     * @return Um objeto Cliente, ou null se não for encontrado.
     */
    public Cliente obter(int id) {
        Cliente cliente = null;
        String sql = "SELECT id, nome, email, telefone FROM cliente WHERE id = ?";

        try (Connection conexao = ConexaoPostgreSQL.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    cliente = new Cliente();
                    cliente.setId(rs.getInt("id"));
                    cliente.setNome(rs.getString("nome"));
                    cliente.setEmail(rs.getString("email"));
                    cliente.setTelefone(rs.getString("telefone"));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao obter cliente por ID: " + e.getMessage());
        }
        return cliente;
    }

    /**
     * Insere um novo cliente no banco de dados.
     * @param nome O nome do cliente.
     * @param email O email do cliente.
     * @param telefone O telefone do cliente.
     * @return true se a inserção foi bem-sucedida, false caso contrário.
     */
    public boolean inserir(String nome, String email, String telefone) {
        String sql = "INSERT INTO cliente (nome, email, telefone) VALUES (?, ?, ?)";
        
        try (Connection conexao = ConexaoPostgreSQL.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, email);
            stmt.setString(3, telefone);

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao inserir cliente: " + e.getMessage());
            return false;
        }
    }

    /**
     * Atualiza os dados de um cliente existente pelo seu identificador.
     * @param nome O novo nome do cliente.
     * @param email O novo email do cliente.
     * @param telefone O novo telefone do cliente.
     * @param id O ID do cliente a ser atualizado.
     * @return true se a atualização foi bem-sucedida, false caso contrário.
     */
    public boolean atualizar(String nome, String email, String telefone, int id) {
        String sql = "UPDATE cliente SET nome = ?, email = ?, telefone = ? WHERE id = ?";
        
        try (Connection conexao = ConexaoPostgreSQL.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setString(1, nome);
            stmt.setString(2, email);
            stmt.setString(3, telefone);
            stmt.setInt(4, id);

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao atualizar cliente: " + e.getMessage());
            return false;
        }
    }

    /**
     * Remove um cliente existente pelo seu identificador.
     * @param id O ID do cliente a ser removido.
     * @return true se a remoção foi bem-sucedida, false caso contrário.
     */
    public boolean remover(int id) {
        String sql = "DELETE FROM cliente WHERE id = ?";
        
        try (Connection conexao = ConexaoPostgreSQL.getConnection();
             PreparedStatement stmt = conexao.prepareStatement(sql)) {

            stmt.setInt(1, id);

            int linhasAfetadas = stmt.executeUpdate();
            return linhasAfetadas > 0;

        } catch (SQLException e) {
            System.err.println("Erro ao remover cliente: " + e.getMessage());
            return false;
        }
    }
}
