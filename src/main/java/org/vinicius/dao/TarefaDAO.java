package org.vinicius.dao;

import org.vinicius.database.Conexao;
import org.vinicius.model.Tarefa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TarefaDAO {

    public void salvarTarefa(Tarefa tarefa) {

        String sql = "INSERT INTO tarefas (titulo,descricao,concluida) values (?,?,?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, tarefa.getTitulo());
            stmt.setString(2, tarefa.getDescricao());
            stmt.setBoolean(3, tarefa.isConcluida());

            stmt.executeUpdate();
            System.out.println("Tarefa cadastrada com sucesso");


        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar tarefas ", e);
        }
    }

    public List<Tarefa> listarTarefa() {
        String sql = "SELECT * FROM tarefas";

        List<Tarefa> tarefas = new ArrayList<>();

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Tarefa tarefa = new Tarefa(
                        rs.getLong("id"),
                        rs.getString("titulo"),
                        rs.getString("descricao"),
                        rs.getBoolean("concluida")
                );

                tarefas.add(tarefa);

            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao listar tarefa ", e);
        }
        return tarefas;
    }

    public Tarefa buscaPorId(Long id) {
        String sql = "SELECT * FROM tarefas WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Tarefa(
                        rs.getLong("id"),
                        rs.getString("titulo"),
                        rs.getString("descricao"),
                        rs.getBoolean("concluida")
                );

            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao buscar tarefa por id", e);
        }


        return null;
    }


    public void atualizarTarefa(Tarefa tarefa) {
        String sql = "UPDATE tarefas SET titulo = ?, descricao = ?, concluida = ? WHERE id = ?";

        try (Connection connection = Conexao.conectar();
             PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, tarefa.getTitulo());
            stmt.setString(2, tarefa.getDescricao());
            stmt.setBoolean(3, tarefa.isConcluida());
            stmt.setLong(4, tarefa.getId());

            int linhasAfetadas = stmt.executeUpdate();


            if (linhasAfetadas > 0) {
                System.out.println("Tarefa atualizada com sucesso");
            } else {
                System.out.println("Nenhuma tarefa com esse Id foi encontrada");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar tarefa", e);
        }
    }


    public void deletarTarefaPorId(Long id) {
        String sql = "DELETE FROM tarefas WHERE id = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, id);

            int linhasAfetadas = stmt.executeUpdate();

            if (linhasAfetadas > 0) {
                System.out.println("Tarefa excluida com sucesso");
            } else {
                System.out.println("Nenhuma tarefa com esse Id foi encontrada");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar tarefa", e);
        }
    }


}
