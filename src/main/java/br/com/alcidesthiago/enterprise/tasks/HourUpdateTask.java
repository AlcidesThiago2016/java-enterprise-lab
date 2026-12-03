package br.com.alcidesthiago.enterprise.tasks;

import br.com.alcidesthiago.enterprise.equipamento.Equipamento;

public class HourUpdateTask implements  Runnable {
    
    private final Equipamento equipamento;
    
    public HourUpdateTask(Equipamento equipamento){
        this.equipamento = equipamento;
    }
    
    @Override
    public void run() {
        for (int i = 0; i < 100_000; i++){
            equipamento.incrementarHorimetro(1.0);
        }
    }
}
