package senai.repository.fornecedor;

import senai.database.Conexao;
import senai.model.Fornecedor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FornecedorRepositoryImpl implements FornecedorRepository{
    @Override
    public Fornecedor criarFornecedor(Fornecedor fornecedor) throws SQLException {
        String command = """
                INSERT INTO Fornecedor
                (
                nome,
                cnpj
                )
                VALUES
                (
                ?,
                ?
                )
                """;
        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(command, Statement.RETURN_GENERATED_KEYS)){
            stmt.setString(1, fornecedor.getNome());
            stmt.setString(2, fornecedor.getCnpj());
            stmt.executeUpdate();
            ResultSet rs = stmt.getGeneratedKeys();
            if(rs.next()) {
                fornecedor.setId(rs.getInt(1));
            }
            return fornecedor;
        }
    }

    @Override
    public Fornecedor buscarPorId(int id) throws SQLException {
        String command = """
                SELECT  
                nome, cnpj
                FROM Fornecedor 
                WHERE id = ? 
                """;
        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(command)){
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if(rs.next()){
                var fornecedor = new Fornecedor(
                        id,
                        rs.getString("nome"),
                        rs.getString("cnpj")
                );
                return fornecedor;
            }
        }
        return null;
    }

    @Override
    public List<Fornecedor> buscarTodos() throws SQLException {
        String command = """
                SELECT 
                id,
                nome,
                cnpj
                FROM Fornecedor
                """;
        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(command)){
            ResultSet rs = stmt.executeQuery();
            List<Fornecedor> listFornecedor = new ArrayList<>();
            while (rs.next()){
                var fornecedor = new Fornecedor(
                        rs.getInt("id"),
                        rs.getString("nome"),
                        rs.getString("cnpj")
                );
                listFornecedor.add(fornecedor);
            }
            return listFornecedor;
        }
    }

    @Override
    public void atualizarFornecedor(Fornecedor fornecedor) throws SQLException {
        String command = """
                UPDATE Fornecedor
                SET nome = ?,
                cnpj = ?
                WHERE id = ?
                """;
        try (Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(command)){
            stmt.setString(1, fornecedor.getNome());
            stmt.setString(2, fornecedor.getCnpj());
            stmt.setInt(3, fornecedor.getId());
            stmt.executeUpdate();
            System.out.println("Fornecedor Atualizado com Sucesso");
        }
    }

    @Override
    public void deletarFornecedor(int id) throws SQLException {
        String command = """
                DELETE from Fornecedor
                WHERE id = ?
                """;
        try(Connection conn = Conexao.conectar();
        PreparedStatement stmt = conn.prepareStatement(command)){
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
/*
       """
            CREATE TABLE Fornecedor (
              id SERIAL PRIMARY KEY,
              nome VARCHAR(100) NOT NULL,
              cnpj VARCHAR(14) UNIQUE NOT NULL
            );
            """;
 */