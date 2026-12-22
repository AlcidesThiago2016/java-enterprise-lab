package br.com.alcidesthiago.enterprise.service;

import br.com.alcidesthiago.enterprise.annotation.Auditable;
import br.com.alcidesthiago.enterprise.annotation.BusinessService;
import br.com.alcidesthiago.enterprise.equipamento.Equipamento;
import br.com.alcidesthiago.enterprise.repository.EquipmentRepository;

import java.util.List;

@BusinessService("Gestao de Equipamentos")
public class EquipmentService {
    
    private final EquipmentRepository<Equipamento> repository;

    public EquipmentService(
        EquipmentRepository<Equipamento> repository) {

        this.repository = repository;
    }
    
    @Auditable(action = "CADASTRAR_EQUIPAMENTO")
    public void cadastrar(Equipamento equipamento) {
        repository.saveOrThrow(equipamento);
    }
    
    public Equipamento buscarPorId(Long id){
        return repository.findByIdOrThrow(id);
    }
    
    @Auditable(action = "ATUALIZAR_HORIMETRO")
    public void atualizarHorimetro(Long id, double novoHorimetro){
        Equipamento equipamento = buscarPorId(id);
        
        equipamento.atualizarHorimetro(novoHorimetro);
    }
    
    @Auditable(action = "REGISTRAR_MANUTENCAO")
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
