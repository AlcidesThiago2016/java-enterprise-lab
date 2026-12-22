package br.com.alcidesthiago.enterprise.maintenance;

public class DrillingMaintenanceStrategy implements  MaintenanceStrategy {
    @Override
    public double getIntervaloHoras() {
        return 500.0;
    }

    @Override
    public long getIntervaloDias() {
        return 30;
    }
}
