package br.com.alcidesthiago.enterprise.exception;

public class DuplicateEquipmentException extends  RuntimeException {
    public DuplicateEquipmentException(Long id) {
        super("Equipamento já cadastrado. ID: " + id);
    }
}
