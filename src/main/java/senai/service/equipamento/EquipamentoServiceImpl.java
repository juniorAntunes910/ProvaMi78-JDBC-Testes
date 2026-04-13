package senai.service.equipamento;

import senai.model.Equipamento;
import senai.repository.equipamento.EquipamentoRepository;
import senai.repository.equipamento.EquipamentoRepositoryImpl;
import senai.repository.fornecedor.FornecedorRepository;
import senai.repository.fornecedor.FornecedorRepositoryImpl;

import java.sql.SQLException;
import java.util.List;

public class EquipamentoServiceImpl implements EquipamentoService{
    private EquipamentoRepository equipamentoRepository = new EquipamentoRepositoryImpl();
    private FornecedorRepository fornecedorRepository = new FornecedorRepositoryImpl();
    @Override
    public Equipamento criarEquipamento(Equipamento equipamento) throws SQLException {
        if(fornecedorRepository.buscarPorId(equipamento.getFornecedorId()) == null ){
            throw  new RuntimeException("Fornecedor inválido ou inexistente!");
        }
        return equipamentoRepository.criarEquipamento(equipamento);
    }

    @Override
    public Equipamento buscarPorId(int id) throws SQLException {
        if(equipamentoRepository.buscarPorId(id) == null){
            throw new RuntimeException("Id do Equipamento não encontrado!");
        }
        return equipamentoRepository.buscarPorId(id);
    }

    @Override
    public List<Equipamento> buscarPorFornecedorId(int fornecedorId) throws SQLException {
        if(fornecedorRepository.buscarPorId(fornecedorId) == null ){
            throw  new RuntimeException("Equipamento não encontrado para atualização!");
        }
        return equipamentoRepository.buscarPorFornecedorId(fornecedorId);
    }

    @Override
    public void atualizarEquipamento(Equipamento equipamento) throws SQLException {
        if(fornecedorRepository.buscarPorId(equipamento.getFornecedorId()) == null ){
            throw  new RuntimeException("Equipamento não encontrado para atualização!");
        }
        equipamentoRepository.atualizarEquipamento(equipamento);
    }

    @Override
    public void deletarEquipamento(int id) throws SQLException {
        if(equipamentoRepository.buscarPorId(id) == null){
            throw new RuntimeException("Equipamento não encontrado para exclusão!");
        }
        equipamentoRepository.deletarEquipamento(id);
    }
}
