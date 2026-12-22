package br.com.alcidesthiago.enterprise.maintenance;

public class GeneratorMaintenanceStrategy implements MaintenanceStrategy{
    @Override
    public double getIntervaloHoras() {
        return 200.0;
    }

    @Override
    public long getIntervaloDias() {
        return 15;
    }
}
