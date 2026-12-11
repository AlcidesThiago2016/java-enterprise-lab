package br.com.alcidesthiago.enterprise.exception;

public class EquipmentNotFoundException extends RuntimeException {
    public EquipmentNotFoundException(Long id) {
        super("Equipamento não encontrado, ID: " + id);
    }
}
