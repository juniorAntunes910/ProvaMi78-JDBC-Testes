package senai.repository.equipamento;

import senai.database.Conexao;
import senai.model.Equipamento;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EquipamentoRepositoryImpl implements EquipamentoRepository {
    @Override
    public Equipamento criarEquipamento(Equipamento equipamento) throws SQLException {
        String command = """
                INSERT INTO Equipamento
                (nome, 
                numero_serie,
                fornecedor_id)
                VALUES
                (?,
                ?,
                ?)
                """;
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(command, Statement.RETURN_GENERATED_KEYS)){
            stmt.setString(1, equipamento.getNome());
            stmt.setString(2, equipamento.getNumeroSerie());
            stmt.setInt(3,equipamento.getFornecedorId());
            stmt.executeUpdate();
            ResultSet rs = stmt.getGeneratedKeys();
            if(rs.next()){
                equipamento.setId(rs.getInt(1));
            }
            return equipamento;
        }
    }

    @Override
    public Equipamento buscarPorId(int id) throws SQLException {
        String command = """
                SELECT 
                nome,
                numero_serie,
                fornecedor_id
                FROM 
                Equipamento
                WHERE id = ?
                """;
        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(command)){
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if(rs.next()){
                var equipamento = new Equipamento(
                  rs.getString("nome"),
                  rs.getString("numero_serie"),
                  rs.getInt("fornecedor_id")
                );
                return equipamento;
            }
        }
        return null;
    }

    @Override
    public List<Equipamento> buscarPorFornecedorId(int fornecedorId) throws SQLException {
        String command = """
                SELECT 
                id,
                nome,
                numero_serie,
                fornecedor_id
                FROM Equipamento 
                WHERE fornecedor_id = ?
                """;
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(command)) {
            stmt.setInt(1, fornecedorId);
            ResultSet rs = stmt.executeQuery();
            List<Equipamento> equipamentoList = new ArrayList<>();
            while (rs.next()) {
                var equipamento = new Equipamento(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("numero_serie"),
                        rs.getInt("fornecedor_id")
                );
                equipamentoList.add(equipamento);
            }
            return equipamentoList;
        }
    }

    @Override
    public void atualizarEquipamento(Equipamento equipamento) throws SQLException {
        String command = """
                UPDATE Equipamento 
                SET nome = ?,
                numero_serie = ?,
                fornecedor_id = ?
                WHERE id = ?
                """;
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(command)) {
            stmt.setString(1, equipamento.getNome());
            stmt.setString(2, equipamento.getNumeroSerie());
            stmt.setInt(3, equipamento.getFornecedorId());
            stmt.setInt(4, equipamento.getId());
            stmt.executeUpdate();
        }
    }

    @Override
    public void deletarEquipamento(int id) throws SQLException {
        String command = """
                DELETE FROM Equipamento
                WHERE id = ?
                """;
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(command)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}



/*
    private static final String CREATE_FORNECEDOR = """
            CREATE TABLE Fornecedor (
              id SERIAL PRIMARY KEY,
              nome VARCHAR(100) NOT NULL,
              cnpj VARCHAR(14) UNIQUE NOT NULL
            );
            """;

    private static final String CREATE_EQUIPAMENTO = """
            CREATE TABLE Equipamento (
              id SERIAL PRIMARY KEY,
              nome VARCHAR(100) NOT NULL,
              numero_serie VARCHAR(50) UNIQUE NOT NULL,
              fornecedor_id INT NOT NULL,
              CONSTRAINT fk_fornecedor FOREIGN KEY (fornecedor_id) REFERENCES Fornecedor(id)
            );
            """;
 */