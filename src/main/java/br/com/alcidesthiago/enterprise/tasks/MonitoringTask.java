package br.com.alcidesthiago.enterprise.tasks;

import br.com.alcidesthiago.enterprise.equipamento.Equipamento;
import br.com.alcidesthiago.enterprise.repository.Repository;

public class MonitoringTask implements Runnable{
    
    private final Repository<Equipamento> repository;
    
    public MonitoringTask(Repository<Equipamento> repository) {
        this.repository = repository;
    }
    
    @Override
    public void run() {

        System.out.println("Iniciando: " + Thread.currentThread().getName());
        
        try {
            Thread.sleep(3000);
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
            return;
        }
        
        repository.listAll()
            .forEach(e -> System.out.println(
                "Monitoramento: " + e.getNome()
                + " - " + e.getHorimetro() + " h"
                + " - " + e.getStatus()
            ));

        System.out.println("Finalizando: " + Thread.currentThread().getName());
    }
}
