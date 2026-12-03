package br.com.alcidesthiago.enterprise.tasks;

import br.com.alcidesthiago.enterprise.equipamento.Equipamento;
import br.com.alcidesthiago.enterprise.repository.Repository;

import javax.swing.plaf.TableHeaderUI;

public class MaintenanceTask implements  Runnable {
    
    private final Repository<Equipamento> repository;

    public MaintenanceTask(Repository<Equipamento> repository) {
        this.repository = repository;
    }

    @Override
    public void run() {

        System.out.println("Thread: " + Thread.currentThread().getName());
        
        try {
            Thread.sleep(2000);
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
            return;
        }
        repository.findPendingMaintenance()
            .forEach(e -> System.out.println(
                "Manutenção pendente: " + e.getNome()
            ));

        System.out.println(
            "Finalizando: " + Thread.currentThread().getName()
        );
    }
}
