package br.com.alcidesthiago.enterprise.repository;

import br.com.alcidesthiago.enterprise.equipamento.Equipamento;
import br.com.alcidesthiago.enterprise.exception.DuplicateEquipmentException;
import br.com.alcidesthiago.enterprise.exception.EquipmentNotFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ListEquipmentRepository <T extends Equipamento> implements EquipmentRepository<T>{
    
    private final List<T> equipamentos = new ArrayList<>();
    
    @Override
    public synchronized void saveOrThrow(T equipamento){
        
        boolean existe = equipamentos.stream()
            .anyMatch(e -> Objects.equals(e.getId(), equipamento.getId()));
        
        if (existe){
            throw new DuplicateEquipmentException(
                equipamento.getId()
            );
        }
        
        equipamentos.add(equipamento);
    }

    @Override
    public synchronized T findByIdOrThrow(Long id) {

        return equipamentos.stream()
            .filter(e -> Objects.equals(e.getId(), id))
            .findFirst()
            .orElseThrow(
                () -> new EquipmentNotFoundException(id)
            );
    }

    @Override
    public synchronized List<T> listAll() {
        return new ArrayList<>(equipamentos);
    }

    @Override
    public synchronized long countPendingMaintenance() {

        return equipamentos.stream()
            .filter(Equipamento::isManutencaoPendente)
            .count();
    }
}
