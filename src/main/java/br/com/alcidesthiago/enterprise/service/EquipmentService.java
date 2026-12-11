package br.com.alcidesthiago.enterprise.service;

import br.com.alcidesthiago.enterprise.equipamento.Equipamento;
import br.com.alcidesthiago.enterprise.repository.Repository;

import java.util.List;

public class EquipmentService {
    
    private final Repository<Equipamento> repository;
    
    public EquipmentService(Repository<Equipamento> repository) {
        this.repository = repository;
    }
    
    public void cadastrar(Equipamento equipamento) {
        repository.saveOrThrow(equipamento);
    }
    
    public Equipamento buscarPorId(Long id){
        return repository.findByIdOrThrow(id);
    }
    
    public void atualizarHorimetro(Long id, double novoHorimetro){
        Equipamento equipamento = buscarPorId(id);
        
        equipamento.atualizarHorimetro(novoHorimetro);
    }
    
    public void registrarManutencao(Long id) {
        Equipamento equipamento = buscarPorId(id);
        
        equipamento.registrarManutencao();
    }
    
    public List<Equipamento> listarTodos() {
        return repository.listAll();
    }
    
    public long contarManutencaoPendentes(){
        return repository.countPendingMaintenance();
    }
}
