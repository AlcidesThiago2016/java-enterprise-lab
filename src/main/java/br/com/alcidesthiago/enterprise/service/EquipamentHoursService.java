package br.com.alcidesthiago.enterprise.service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class EquipamentHoursService {
    
    private final Map<Long, Double> horasTrabalhadas =
        new ConcurrentHashMap<>();
    
    public void registrarHoras(Long id, double horas){
        horasTrabalhadas.merge(id, horas, Double::sum);
    }
    
    public double consultarHoras(Long id) {
        return horasTrabalhadas.getOrDefault(id, 0.0);
    }
}
