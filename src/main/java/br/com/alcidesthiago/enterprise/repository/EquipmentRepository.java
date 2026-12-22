package br.com.alcidesthiago.enterprise.repository;

import br.com.alcidesthiago.enterprise.equipamento.Equipamento;

import java.util.List;

public interface EquipmentRepository<T extends Equipamento>{
    
    void saveOrThrow(T equipamento);
    
    T findByIdOrThrow(Long id);
    
    List<T> listAll();
    
    long countPendingMaintenance();
}
