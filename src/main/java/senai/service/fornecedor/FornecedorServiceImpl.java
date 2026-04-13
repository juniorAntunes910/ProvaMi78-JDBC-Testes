package senai.service.fornecedor;

import senai.model.Fornecedor;
import senai.repository.fornecedor.FornecedorRepository;
import senai.repository.fornecedor.FornecedorRepositoryImpl;

import java.sql.SQLException;
import java.util.List;

public class FornecedorServiceImpl implements FornecedorService{
    private FornecedorRepository fornecedorRepository = new FornecedorRepositoryImpl();
    @Override
    public Fornecedor criarFornecedor(Fornecedor fornecedor) throws SQLException {
        return fornecedorRepository.criarFornecedor(fornecedor);
    }

    @Override
    public Fornecedor buscarPorId(int id) throws SQLException {
        if(fornecedorRepository.buscarPorId(id) == null){
            throw new RuntimeException("Id do Fornecedor não encontrado!");
        }
        return fornecedorRepository.buscarPorId(id);
    }

    @Override
    public List<Fornecedor> buscarTodos() throws SQLException {

        return fornecedorRepository.buscarTodos();
    }

    @Override
    public void atualizarFornecedor(Fornecedor fornecedor) throws SQLException {
        if(fornecedorRepository.buscarPorId(fornecedor.getId()) == null){
            throw new RuntimeException("Id do fornecedor não encontrado!");
        }
        fornecedorRepository.atualizarFornecedor(fornecedor);
    }

    @Override
    public void deletarFornecedor(int id) throws SQLException {
        if(fornecedorRepository.buscarPorId(id) == null){
            throw new RuntimeException("Id do Fornecedor não encontrado!");
        }
        fornecedorRepository.deletarFornecedor(id);
    }
}
