package br.com.alcidesthiago.enterprise.tasks;

import br.com.alcidesthiago.enterprise.equipamento.Equipamento;
import br.com.alcidesthiago.enterprise.repository.Repository;

public class EquipamentRegistrationTask implements  Runnable {
    
    private final Repository<Equipamento> repository;
    private final long idInicial;
    
    public EquipamentRegistrationTask(
        Repository<Equipamento> repository,
        long idInicial) {
        this.repository = repository;
        this.idInicial = idInicial;
    }
    
    @Override
    public void run() {
        for (int i = 0; i < 10_000; i++){
            
            long id = idInicial + i;
            
            Equipamento equipamento = new Equipamento(
                id,
                "Equipamento " + id,
                "TESTE",
                "CZM",
                100.0
            );
            repository.save(equipamento);
        }
    }
}
