package br.com.alcidesthiago.enterprise.maintenance;

public class TruckMaintenanceStrategy implements  MaintenanceStrategy {
    @Override
    public double getIntervaloHoras() {
        return 250.0;
    }

    @Override
    public long getIntervaloDias() {
        return 60;
    }
}
