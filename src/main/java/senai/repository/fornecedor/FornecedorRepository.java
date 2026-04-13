package senai.repository.fornecedor;

import senai.model.Fornecedor;

import java.sql.SQLException;
import java.util.List;

public interface FornecedorRepository {
    Fornecedor criarFornecedor(Fornecedor fornecedor) throws SQLException;
    Fornecedor buscarPorId(int id) throws SQLException;
    List<Fornecedor> buscarTodos() throws SQLException;
    void atualizarFornecedor(Fornecedor fornecedor) throws SQLException;
    void deletarFornecedor(int id) throws SQLException;
}


/*
package senai.service.fornecedor;

import senai.model.Fornecedor;

import java.sql.SQLException;
import java.util.List;

public interface FornecedorService {
    public Fornecedor criarFornecedor(Fornecedor fornecedor) throws SQLException;

    public Fornecedor buscarPorId(int id) throws SQLException;

    public List<Fornecedor> buscarTodos() throws SQLException;

    public void atualizarFornecedor(Fornecedor fornecedor) throws SQLException;

    public void deletarFornecedor(int id) throws SQLException;
}

 */