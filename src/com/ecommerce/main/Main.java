/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author aluno
 */
package com.ecommerce.main;

import com.ecommerce.dao.ClienteDAO;
import com.ecommerce.modelo.Cliente;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ClienteDAO clienteDAO = new ClienteDAO();

        System.out.println("--- INICIANDO TESTES DO CLIENTEDAO ---");

        // 1. INSERÇÃO
        System.out.println("\n[TESTE] Inserindo novos clientes...");
        clienteDAO.inserir("João Silva", "joao.silva@email.com", "11987654321");
        clienteDAO.inserir("Maria Oliveira", "maria.o@email.com", "21912345678");
        clienteDAO.inserir("Carlos Pereira", "carlos.p@email.com", "31955554444");

        // 2. OBTER TODAS
        System.out.println("\n[TESTE] Listando todos os clientes:");
        List<Cliente> clientes = clienteDAO.obterTodas();
        for (Cliente cliente : clientes) {
            System.out.println(cliente);
        }

        // 3. OBTER POR ID
        if (!clientes.isEmpty()) {
            int idParaTestar = clientes.get(0).getId();
            System.out.println("\n[TESTE] Buscando cliente com ID: " + idParaTestar);
            Cliente clienteEncontrado = clienteDAO.obter(idParaTestar);
            System.out.println("Cliente encontrado: " + clienteEncontrado);

            // 4. ATUALIZAÇÃO
            System.out.println("\n[TESTE] Atualizando cliente com ID: " + idParaTestar);
            boolean atualizou = clienteDAO.atualizar(
                clienteEncontrado.getNome(),
                "carlos.pereira.novo@email.com", 
                "31999998888",
                idParaTestar
            );
            
            if (atualizou) {
                System.out.println("Cliente atualizado com sucesso!");
                Cliente clienteAtualizado = clienteDAO.obter(idParaTestar);
                System.out.println("Dados após atualização: " + clienteAtualizado);
            } else {
                System.out.println("Falha ao atualizar o cliente.");
            }

            // 5. REMOÇÃO
            System.out.println("\n[TESTE] Removendo cliente com ID: " + idParaTestar);
            boolean removeu = clienteDAO.remover(idParaTestar);
             if (removeu) {
                System.out.println("Cliente removido com sucesso!");
             } else {
                 System.out.println("Falha ao remover o cliente.");
             }
             
            // Listando todos novamente
            System.out.println("\n[TESTE] Listando clientes após a remoção:");
            clientes = clienteDAO.obterTodas();
            for (Cliente cliente : clientes) {
                System.out.println(cliente);
            }
        }
        
        System.out.println("\n--- FIM DOS TESTES ---");
    }
}