package br.com.alcidesthiago.enterprise.maintenance;

public class StandardMaintenanceStrategy implements  MaintenanceStrategy {
    
    @Override
    public double getIntervaloHoras(){
        return 500.0;
    }

    @Override
    public long getIntervaloDias() {
        return 30;
    }

}
