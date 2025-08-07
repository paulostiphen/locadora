package org.example.dao;

import org.example.models.Aluguel;
import org.example.models.AluguelDevolucao;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AluguelDAO {

    public void cadastrarAluguel(Aluguel aluguel) {
        String query = "INSERT INTO aluguel (cliente_id, filme_id, dataAluguel, dataDevolucao) VALUES (?, ?, ?, ?)";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, aluguel.getClienteId());
            stmt.setInt(2, aluguel.getFilmeId());
            stmt.setDate(3, Date.valueOf(aluguel.getAluguel())); // LocalDate -> java.sql.Date
            if (aluguel.getDataDevolucao() != null) {
                stmt.setDate(4, Date.valueOf(String.valueOf(aluguel.getDataDevolucao())));
            }


            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<AluguelDevolucao> listarAlugueisDevolucoes() {
        List<AluguelDevolucao> devolucoes = new ArrayList<>();

        String query = "SELECT a.id AS id, " +
                "       f.titulo AS tituloFilme, " +
                "       c.nome AS nomeCliente, " +
                "       a.dataAluguel AS dataAluguel " +
                "FROM aluguel a " +
                "LEFT JOIN filme f ON a.filme_id = f.id " +
                "LEFT JOIN cliente c ON a.cliente_id = c.id " +
                "WHERE a.dataDevolucao IS NULL";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String tituloFilme = rs.getString("tituloFilme");
                String nomeCliente = rs.getString("nomeCliente");

                Date dataSql = rs.getDate("dataAluguel");
                LocalDate dataAluguel = dataSql != null ? dataSql.toLocalDate() : null;

                AluguelDevolucao devolucao = new AluguelDevolucao(id, dataAluguel, tituloFilme, nomeCliente);
                devolucoes.add(devolucao);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return devolucoes;
    }
}
