package br.com.alcidesthiago.enterprise.repository;

import br.com.alcidesthiago.enterprise.equipamento.Equipamento;
import br.com.alcidesthiago.enterprise.equipamento.StatusEquipamento;

import java.time.LocalDate;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public class Repository <T extends Equipamento>{
    
    private final Map<Long , T> registros = new ConcurrentHashMap<>();
    
    public void save(T equipamento) {
        registros.put(equipamento.getId(), equipamento);
    }
    
    public boolean saveIfAbsent(T equipamento) {
        return  registros.putIfAbsent(
            equipamento.getId(),
            equipamento
        ) == null;
    }
    
    public Optional<T> findById(Long id) {
        return  Optional.ofNullable(registros.get(id));
    }
    
    public List<T> listAll() {
        return registros.values()
            .stream()
            .toList();
    }
    
   public List<T> findByHours(double hoursMin) {
        return registros.values()
            .stream()
            .filter(e -> e.getHorimetro() > hoursMin)
            .toList();
   } 
   
   public List<T> findByStatus(StatusEquipamento status){
        return registros.values()
            .stream()
            .filter(e -> e.getStatus() == status)
            .toList();
   }
   
   public List<T> listByHour() {
        return registros.values()
            .stream()
            .sorted(Comparator.comparingDouble(
                Equipamento::getHorimetro
            ).reversed()).toList();
   }
   
   public List<T> listByName(){
        return registros.values()
            .stream()
            .sorted(Comparator.comparing(Equipamento::getNome))
            .toList();
   }
   
   public long contByStatus(StatusEquipamento status){
        return registros.values()
            .stream()
            .filter(e -> e.getStatus() == status)
            .count();
   }
   
   public boolean remove(Long id){
        return registros.remove(id) != null;
   }
   
   public List<T> findPendingMaintenance(){
        return registros.values()
            .stream()
            .filter(Equipamento::isManutencaoPendente)
            .toList();
   }
   
   public List<T> listByNextMaintenance() {
        return registros.values()
            .stream()
            .sorted(Comparator.comparing(
                e -> e.calcularProximaManutencao()
                    .orElse(LocalDate.MIN)
            ))
            .toList();
   }
   
   public long countPendingMaintenance(){
        return registros.values()
            .stream()
            .filter(Equipamento::isManutencaoPendente)
            .count();
   }
   
   public T findOrCreate(Long id, Function<Long, T> factory){
        return registros.computeIfAbsent(id, factory);
   }
    
}
